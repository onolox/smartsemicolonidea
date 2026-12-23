import com.intellij.codeInsight.editorActions.BackspaceHandlerDelegate;
import com.intellij.openapi.editor.Caret;
import com.intellij.openapi.editor.CaretModel;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.Editor;
import com.intellij.psi.PsiFile;

public class SBackspace extends BackspaceHandlerDelegate {
    private boolean charDeleted = false;

    @Override
    public void beforeCharDeleted(char c, PsiFile psiFile, Editor editor) {
        if (SSemicolon.pontoVirgula)                // Se clicar backspace o ponto e virgula volta a posição inicial do carret
        {
            final Document document = editor.getDocument();
            final CaretModel caretModel = editor.getCaretModel();
            final Caret caret = caretModel.getCurrentCaret();

            if ((caretModel.getVisualPosition().getLine() == SSemicolon.linhaPontoVirgula) && (caretModel.getVisualPosition().getColumn() == SSemicolon.colunaAtual)
                    && document.getCharsSequence().length() > SSemicolon.posicaoPontoVirgula && document.getCharsSequence().charAt(SSemicolon.posicaoPontoVirgula) == ';') {

                // Not Undo: the IDE groups the ";" with the text typed before it, and would remove both
                document.deleteString(SSemicolon.posicaoPontoVirgula, SSemicolon.posicaoPontoVirgula + 1);
                document.insertString(caret.getOffset(), ";" + c);
                caret.moveToOffset(caret.getOffset() + 2);
            }
            charDeleted = false;
            SSemicolon.pontoVirgula = false;
        }
        else {
            charDeleted = true;
        }
    }

    @Override
    public boolean charDeleted(char c, PsiFile psiFile, Editor editor) {
        return charDeleted;
    }
}
