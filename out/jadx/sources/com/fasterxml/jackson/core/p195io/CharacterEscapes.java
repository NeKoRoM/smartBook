package com.fasterxml.jackson.core.p195io;

import com.fasterxml.jackson.core.SerializableString;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
public abstract class CharacterEscapes implements Serializable {
    /* JADX INFO: renamed from: c */
    public static int[] m62235c() {
        int[] iArrM62226e = CharTypes.m62226e();
        return Arrays.copyOf(iArrM62226e, iArrM62226e.length);
    }

    /* JADX INFO: renamed from: a */
    public abstract int[] mo62074a();

    /* JADX INFO: renamed from: b */
    public abstract SerializableString mo62075b(int i3);
}
