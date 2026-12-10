package com.yandex.div.core.downloader;

import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.view2.Div2View;

/* JADX INFO: loaded from: classes8.dex */
@PublicApi
public interface DivDownloader {

    /* JADX INFO: renamed from: a */
    public static final DivDownloader f131976a = new DivDownloader() { // from class: com.yandex.div.core.downloader.a
        @Override // com.yandex.div.core.downloader.DivDownloader
        /* JADX INFO: renamed from: a */
        public final LoadReference mo120311a(Div2View div2View, String str, DivPatchDownloadCallback divPatchDownloadCallback) {
            return AbstractC18873b.m120350a(div2View, str, divPatchDownloadCallback);
        }
    };

    /* JADX INFO: renamed from: a */
    LoadReference mo120311a(Div2View div2View, String str, DivPatchDownloadCallback divPatchDownloadCallback);
}
