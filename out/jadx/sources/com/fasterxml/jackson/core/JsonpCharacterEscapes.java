package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p195io.CharacterEscapes;
import com.fasterxml.jackson.core.p195io.SerializedString;

/* JADX INFO: loaded from: classes8.dex */
public class JsonpCharacterEscapes extends CharacterEscapes {

    /* JADX INFO: renamed from: b */
    private static final int[] f69487b = CharacterEscapes.m62235c();

    /* JADX INFO: renamed from: c */
    private static final SerializedString f69488c = new SerializedString("\\u2028");

    /* JADX INFO: renamed from: d */
    private static final SerializedString f69489d = new SerializedString("\\u2029");

    /* JADX INFO: renamed from: f */
    private static final JsonpCharacterEscapes f69490f = new JsonpCharacterEscapes();

    /* JADX INFO: renamed from: d */
    public static JsonpCharacterEscapes m62073d() {
        return f69490f;
    }

    @Override // com.fasterxml.jackson.core.p195io.CharacterEscapes
    /* JADX INFO: renamed from: a */
    public int[] mo62074a() {
        return f69487b;
    }

    @Override // com.fasterxml.jackson.core.p195io.CharacterEscapes
    /* JADX INFO: renamed from: b */
    public SerializableString mo62075b(int i3) {
        if (i3 == 8232) {
            return f69488c;
        }
        if (i3 != 8233) {
            return null;
        }
        return f69489d;
    }
}
