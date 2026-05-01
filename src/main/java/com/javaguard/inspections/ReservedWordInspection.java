package com.javaguard.inspections;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.*;
import com.javaguard.fixes.RenameReservedWordFix;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ReservedWordInspection extends AbstractBaseJavaLocalInspectionTool {

    private static final Set<String> RESERVED_WORDS = Set.of(
        "abstract", "assert", "boolean", "break", "byte",
        "case", "catch", "char", "class", "const",
        "continue", "default", "do", "double", "else",
        "enum", "extends", "final", "finally", "float",
        "for", "goto", "if", "implements", "import",
        "instanceof", "int", "interface", "long", "native",
        "new", "package", "private", "protected", "public",
        "return", "short", "static", "strictfp", "super",
        "switch", "synchronized", "this", "throw", "throws",
        "transient", "try", "void", "volatile", "while"
    );

    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        return new JavaElementVisitor() {

            @Override
            public void visitLocalVariable(@NotNull PsiLocalVariable variable) {
                super.visitLocalVariable(variable);
                checkName(variable.getNameIdentifier(), variable.getName(), holder);
            }

            @Override
            public void visitParameter(@NotNull PsiParameter parameter) {
                super.visitParameter(parameter);
                checkName(parameter.getNameIdentifier(), parameter.getName(), holder);
            }

            @Override
            public void visitField(@NotNull PsiField field) {
                super.visitField(field);
                checkName(field.getNameIdentifier(), field.getName(), holder);
            }
        };
    }

    private void checkName(PsiIdentifier identifier, String name, ProblemsHolder holder) {
        if (name != null && RESERVED_WORDS.contains(name)) {
            holder.registerProblem(
                identifier,
                "'" + name + "' is a reserved keyword and cannot be used as an identifier",
                new RenameReservedWordFix(name)
            );
        }
    }
}
