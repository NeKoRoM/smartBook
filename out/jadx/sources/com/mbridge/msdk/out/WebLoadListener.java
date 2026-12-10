package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes9.dex */
public interface WebLoadListener {
    void onFailed(String str, int i3, int i4, int i5, String str2, String str3);

    void onProgress(String str, int i3, int i4, int i5, String str2, String str3);

    void onSucess(String str, int i3, int i4, int i5, String str2, String str3);
}
