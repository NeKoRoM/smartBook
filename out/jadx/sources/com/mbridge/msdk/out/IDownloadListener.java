package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes13.dex */
public interface IDownloadListener {
    void onEnd(int i3, int i4, String str);

    void onProgressUpdate(int i3);

    void onStart();

    void onStatus(int i3);
}
