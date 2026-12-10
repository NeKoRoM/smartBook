package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes11.dex */
final class OneofInfo {
    private final Field caseField;

    /* JADX INFO: renamed from: id */
    private final int f88717id;
    private final Field valueField;

    public OneofInfo(int i3, Field field, Field field2) {
        this.f88717id = i3;
        this.caseField = field;
        this.valueField = field2;
    }

    public Field getCaseField() {
        return this.caseField;
    }

    public int getId() {
        return this.f88717id;
    }

    public Field getValueField() {
        return this.valueField;
    }
}
