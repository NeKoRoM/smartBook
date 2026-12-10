package com.p346my.target.common.models;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public class Disclaimer {
    public final int disclaimerType;

    @NonNull
    public final String text;

    public Disclaimer(int i3, @NonNull String str) {
        this.disclaimerType = i3;
        this.text = str;
    }

    public String toString() {
        return "Disclaimer{disclaimerType=" + this.disclaimerType + ", text='" + this.text + "'}";
    }
}
