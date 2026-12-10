/*
 * Decompiled with CFR 0.152.
 */
package org.meteordev.starscript;

public enum Instruction {
    Constant,
    Null,
    True,
    False,
    Add,
    Subtract,
    Multiply,
    Divide,
    Modulo,
    Power,
    BitwiseAnd,
    BitwiseOr,
    BitwiseXor,
    BitwiseNot,
    LeftShift,
    RightShift,
    UnsignedRightShift,
    AddConstant,
    Pop,
    Not,
    Negate,
    Equals,
    NotEquals,
    Greater,
    GreaterEqual,
    Less,
    LessEqual,
    Variable,
    Get,
    Call,
    Jump,
    JumpIfTrue,
    JumpIfFalse,
    Section,
    Append,
    ConstantAppend,
    VariableAppend,
    GetAppend,
    CallAppend,
    VariableGet,
    VariableGetAppend,
    End;

    private static final Instruction[] values;

    public static Instruction valueOf(int i) {
        return values[i];
    }

    static {
        values = Instruction.values();
    }
}

