package com.yandex.div.core;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u00012\u00020\u0002:\u0001\u0007J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/Disposable;", "Ljava/lang/AutoCloseable;", "Ljava/io/Closeable;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "u8", "Companion", "div-core_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface Disposable extends AutoCloseable, Closeable {

    /* JADX INFO: renamed from: u8, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f131686a;

    /* JADX INFO: renamed from: v8 */
    public static final Disposable f131685v8 = new Disposable() { // from class: com.yandex.div.core.a
        @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
        public final void close() {
            AbstractC18862b.m120139a();
        }
    };

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/Disposable$Companion;", "", "()V", "NULL", "Lcom/yandex/div/core/Disposable;", "div-core_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f131686a = new Companion();

        private Companion() {
        }
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    void close();
}
