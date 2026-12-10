package com.yandex.div.storage.database;

import android.database.Cursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.util.IOUtils;
import java.io.Closeable;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/storage/database/ReadState;", "Ljava/io/Closeable;", "Lkotlin/Function0;", "", "onCloseState", "Ljavax/inject/Provider;", "Landroid/database/Cursor;", "cursorProvider", "<init>", "(Lkotlin/jvm/functions/Function0;Ljavax/inject/Provider;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "c", "Ljavax/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/database/Cursor;", "_cursor", "a", "()Landroid/database/Cursor;", "cursor", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ReadState implements Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 onCloseState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider cursorProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Cursor _cursor;

    public ReadState(Function0 onCloseState, Provider cursorProvider) {
        Intrinsics.m151744j(onCloseState, "onCloseState");
        Intrinsics.m151744j(cursorProvider, "cursorProvider");
        this.onCloseState = onCloseState;
        this.cursorProvider = cursorProvider;
    }

    public /* synthetic */ ReadState(Function0 function0, Provider provider, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new Function0<Unit>() { // from class: com.yandex.div.storage.database.ReadState.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168519invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168519invoke() {
            }
        } : function0, provider);
    }

    /* JADX INFO: renamed from: a */
    public final Cursor m124372a() {
        if (this._cursor != null) {
            throw new RuntimeException("Cursor should be called only once");
        }
        Cursor c3 = (Cursor) this.cursorProvider.get();
        this._cursor = c3;
        Intrinsics.m151743i(c3, "c");
        return c3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtils.m123532a(this._cursor);
        this.onCloseState.invoke();
    }
}
