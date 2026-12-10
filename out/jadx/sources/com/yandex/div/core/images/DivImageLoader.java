package com.yandex.div.core.images;

/* JADX INFO: loaded from: classes8.dex */
public interface DivImageLoader {
    Boolean hasSvgSupport();

    LoadReference loadImage(String str, DivImageDownloadCallback divImageDownloadCallback);

    LoadReference loadImage(String str, DivImageDownloadCallback divImageDownloadCallback, int i3);

    LoadReference loadImageBytes(String str, DivImageDownloadCallback divImageDownloadCallback);

    LoadReference loadImageBytes(String str, DivImageDownloadCallback divImageDownloadCallback, int i3);
}
