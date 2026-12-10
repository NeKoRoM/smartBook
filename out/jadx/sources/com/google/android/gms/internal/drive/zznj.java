package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes5.dex */
final class zznj extends IllegalArgumentException {
    zznj(int i3, int i4) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unpaired surrogate at index ");
        sb.append(i3);
        sb.append(" of ");
        sb.append(i4);
        super(sb.toString());
    }
}
