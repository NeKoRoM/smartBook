package com.arkivanov.decompose;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0006\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/arkivanov/decompose/GettingList;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/collections/AbstractList;", "", "size", "Lkotlin/Function1;", "get", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "index", "(I)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getSize", "()I", "c", "Lkotlin/jvm/functions/Function1;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class GettingList<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 get;

    public GettingList(int i3, Function1 get) {
        Intrinsics.m151744j(get, "get");
        this.size = i3;
        this.get = get;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int index) {
        return this.get.invoke(Integer.valueOf(index));
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.size;
    }
}
