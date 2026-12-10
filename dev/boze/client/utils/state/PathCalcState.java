/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client.utils.state;

public final class PathCalcState
extends Enum {
    public static final PathCalcState CALC_STARTED;
    public static final PathCalcState CALC_FINISHED_NOW_EXECUTING;
    public static final PathCalcState CALC_FAILED;
    public static final PathCalcState NEXT_SEGMENT_CALC_STARTED;
    public static final PathCalcState NEXT_SEGMENT_CALC_FINISHED;
    public static final PathCalcState CONTINUING_ONTO_PLANNED_NEXT;
    public static final PathCalcState SPLICING_ONTO_NEXT_EARLY;
    public static final PathCalcState AT_GOAL;
    public static final PathCalcState PATH_FINISHED_NEXT_STILL_CALCULATING;
    public static final PathCalcState NEXT_CALC_FAILED;
    public static final PathCalcState DISCARD_NEXT;
    public static final PathCalcState CANCELED;
    public static final PathCalcState OTHER;
    private static final /* synthetic */ PathCalcState[] a;
    private static final long b;

    public static PathCalcState[] values() {
        return (PathCalcState[])a.clone();
    }

    public static PathCalcState valueOf(String string) {
        return Enum.valueOf(PathCalcState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PathCalcState() {
        void var2_-1;
        void var1_-1;
    }

    private static PathCalcState[] a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return new PathCalcState[]{CALC_STARTED, CALC_FINISHED_NOW_EXECUTING, CALC_FAILED, NEXT_SEGMENT_CALC_STARTED, NEXT_SEGMENT_CALC_FINISHED, CONTINUING_ONTO_PLANNED_NEXT, SPLICING_ONTO_NEXT_EARLY, AT_GOAL, PATH_FINISHED_NEXT_STILL_CALCULATING, NEXT_CALC_FAILED, DISCARD_NEXT, CANCELED, OTHER};
    }

    static {
        b = 134023894220428L;
        long l = b ^ 0x2A25B427D28L;
        long l2 = l ^ 0x4CAB3E9A9175L;
        CALC_STARTED = new PathCalcState("CALC_STARTED", 0);
        CALC_FINISHED_NOW_EXECUTING = new PathCalcState("CALC_FINISHED_NOW_EXECUTING", 1);
        CALC_FAILED = new PathCalcState("CALC_FAILED", 2);
        NEXT_SEGMENT_CALC_STARTED = new PathCalcState("NEXT_SEGMENT_CALC_STARTED", 3);
        NEXT_SEGMENT_CALC_FINISHED = new PathCalcState("NEXT_SEGMENT_CALC_FINISHED", 4);
        CONTINUING_ONTO_PLANNED_NEXT = new PathCalcState("CONTINUING_ONTO_PLANNED_NEXT", 5);
        SPLICING_ONTO_NEXT_EARLY = new PathCalcState("SPLICING_ONTO_NEXT_EARLY", 6);
        AT_GOAL = new PathCalcState("AT_GOAL", 7);
        PATH_FINISHED_NEXT_STILL_CALCULATING = new PathCalcState("PATH_FINISHED_NEXT_STILL_CALCULATING", 8);
        NEXT_CALC_FAILED = new PathCalcState("NEXT_CALC_FAILED", 9);
        DISCARD_NEXT = new PathCalcState("DISCARD_NEXT", 10);
        CANCELED = new PathCalcState("CANCELED", 11);
        OTHER = new PathCalcState("OTHER", 12);
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        a = PathCalcState.a(objectArray);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

