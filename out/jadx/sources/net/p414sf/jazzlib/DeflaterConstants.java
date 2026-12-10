package net.p414sf.jazzlib;

import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes9.dex */
interface DeflaterConstants {

    /* JADX INFO: renamed from: a */
    public static final int f183798a = Math.min(Settings.DEFAULT_INITIAL_WINDOW_SIZE, 65531);

    /* JADX INFO: renamed from: b */
    public static final int[] f183799b = {0, 4, 4, 4, 4, 8, 8, 8, 32, 32};

    /* JADX INFO: renamed from: c */
    public static final int[] f183800c = {0, 4, 5, 6, 4, 16, 16, 32, 128, 258};

    /* JADX INFO: renamed from: d */
    public static final int[] f183801d = {0, 8, 16, 32, 16, 32, 128, 128, 258, 258};

    /* JADX INFO: renamed from: e */
    public static final int[] f183802e = {0, 4, 8, 32, 16, 32, 128, 256, 1024, 4096};

    /* JADX INFO: renamed from: f */
    public static final int[] f183803f = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2};
}
