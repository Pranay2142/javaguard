package com.javaguard.fixes;

import com.intellij.codeInspection.LocalQuickFix;
import com.intellij.codeInspection.ProblemDescriptor;
import com.intellij.openapi.project.Project;
import com.intellij.psi.*;
import org.jetbrains.annotations.NotNull;

public class RenameReservedWordFix implements LocalQuickFix {

    private final String reservedWord;

    public RenameReservedWordFix(String reservedWord) {
        this.reservedWord = reservedWord;
    }

    @Override
    public @NotNull String getName() {
        return "Rename '" + reservedWord + "' to 'my_" + reservedWord + "'";
    }

    @Override
    public @NotNull String getFamilyName() {
        return "JavaGuard Fixes";
    }

    @Override
    public void applyFix(@NotNull Project project, @NotNull ProblemDescriptor descriptor) {
        PsiElement element = descriptor.getPsiElement();
        String newName = "my_" + reservedWord;

        PsiElementFactory factory = JavaPsiFacade.getInstance(project).getElementFactory();
        PsiIdentifier newIdentifier = factory.createIdentifier(newName);
        element.replace(newIdentifier);
    }
}
