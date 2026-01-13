package net.paishofish49.jsonclientcontroller.dataHelpers;

public interface BranchChecker {
    public BranchChecker has(ArgumentElement.Branch<?> branch, String type);
    public boolean hasLast(ArgumentElement.Branch<?> branch, String type);
}
