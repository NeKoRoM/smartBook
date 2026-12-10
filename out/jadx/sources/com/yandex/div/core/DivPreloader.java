package com.yandex.div.core;

import android.graphics.drawable.PictureDrawable;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.core.extension.DivExtensionController;
import com.yandex.div.core.images.CachedBitmap;
import com.yandex.div.core.images.DivImageDownloadCallback;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.player.DivPlayerPreloader;
import com.yandex.div.core.view2.DivImagePreloader;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.core.DivVisitor;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTabs;
import com.yandex.div2.DivVideoSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0017\u0018\u0000 !2\u00020\u0001:\u0007\"#$%&'(B5\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006)"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader;", "", "Lcom/yandex/div/core/view2/DivImagePreloader;", "imagePreloader", "Lcom/yandex/div/core/DivCustomViewAdapter;", "customViewAdapter", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", "customContainerViewAdapter", "Lcom/yandex/div/core/extension/DivExtensionController;", "extensionController", "Lcom/yandex/div/core/player/DivPlayerPreloader;", "videoPreloader", "<init>", "(Lcom/yandex/div/core/view2/DivImagePreloader;Lcom/yandex/div/core/DivCustomViewAdapter;Lcom/yandex/div/core/DivCustomContainerViewAdapter;Lcom/yandex/div/core/extension/DivExtensionController;Lcom/yandex/div/core/player/DivPlayerPreloader;)V", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/core/DivPreloader$Callback;", "callback", "Lcom/yandex/div/core/DivPreloader$Ticket;", "h", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/DivPreloader$Callback;)Lcom/yandex/div/core/DivPreloader$Ticket;", "a", "Lcom/yandex/div/core/view2/DivImagePreloader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/DivCustomViewAdapter;", "c", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/extension/DivExtensionController;", "e", "Lcom/yandex/div/core/player/DivPlayerPreloader;", "f", "Callback", "Companion", "DownloadCallback", "PreloadReference", "PreloadVisitor", "Ticket", "TicketImpl", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivPreloader {

    /* JADX INFO: renamed from: f */
    private static final Companion f131797f = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final Callback f131798g = new Callback() { // from class: com.yandex.div.core.i
        @Override // com.yandex.div.core.DivPreloader.Callback
        /* JADX INFO: renamed from: a */
        public final void mo120046a(boolean z2) {
            DivPreloader.m120038b(z2);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivImagePreloader imagePreloader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivCustomViewAdapter customViewAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivCustomContainerViewAdapter customContainerViewAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivExtensionController extensionController;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DivPlayerPreloader videoPreloader;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$Callback;", "", "", "hasErrors", "", "a", "(Z)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface Callback {
        /* JADX INFO: renamed from: a */
        void mo120046a(boolean hasErrors);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$Companion;", "", "()V", "NO_CALLBACK", "Lcom/yandex/div/core/DivPreloader$Callback;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$DownloadCallback;", "Lcom/yandex/div/core/images/DivImageDownloadCallback;", "Lcom/yandex/div/core/DivPreloader$Callback;", "callback", "<init>", "(Lcom/yandex/div/core/DivPreloader$Callback;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "f", "Lcom/yandex/div/core/images/CachedBitmap;", "cachedBitmap", "c", "(Lcom/yandex/div/core/images/CachedBitmap;)V", "Landroid/graphics/drawable/PictureDrawable;", "pictureDrawable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/drawable/PictureDrawable;)V", "a", "e", "Lcom/yandex/div/core/DivPreloader$Callback;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "downloadsLeftCount", "failures", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", C14170v8.h.f104169d0, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class DownloadCallback extends DivImageDownloadCallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Callback callback;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private AtomicInteger downloadsLeftCount;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private AtomicInteger failures;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private AtomicBoolean started;

        public DownloadCallback(Callback callback) {
            Intrinsics.m151744j(callback, "callback");
            this.callback = callback;
            this.downloadsLeftCount = new AtomicInteger(0);
            this.failures = new AtomicInteger(0);
            this.started = new AtomicBoolean(false);
        }

        /* JADX INFO: renamed from: d */
        private final void m120047d() {
            this.downloadsLeftCount.decrementAndGet();
            if (this.downloadsLeftCount.get() == 0 && this.started.get()) {
                this.callback.mo120046a(this.failures.get() != 0);
            }
        }

        @Override // com.yandex.div.core.images.DivImageDownloadCallback
        /* JADX INFO: renamed from: a */
        public void mo120048a() {
            this.failures.incrementAndGet();
            m120047d();
        }

        @Override // com.yandex.div.core.images.DivImageDownloadCallback
        /* JADX INFO: renamed from: b */
        public void mo120049b(PictureDrawable pictureDrawable) {
            Intrinsics.m151744j(pictureDrawable, "pictureDrawable");
            m120047d();
        }

        @Override // com.yandex.div.core.images.DivImageDownloadCallback
        /* JADX INFO: renamed from: c */
        public void mo120050c(CachedBitmap cachedBitmap) {
            Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
            m120047d();
        }

        /* JADX INFO: renamed from: e */
        public final void m120051e() {
            this.started.set(true);
            if (this.downloadsLeftCount.get() == 0) {
                this.callback.mo120046a(this.failures.get() != 0);
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m120052f() {
            this.downloadsLeftCount.incrementAndGet();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$PreloadReference;", "", "", "cancel", "()V", "a", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface PreloadReference {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.f131809a;

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$PreloadReference$Companion;", "", "<init>", "()V", "Lcom/yandex/div/core/DivPreloader$PreloadReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/DivPreloader$PreloadReference;", "c", "()Lcom/yandex/div/core/DivPreloader$PreloadReference;", "EMPTY", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ Companion f131809a = new Companion();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private static final PreloadReference EMPTY = new PreloadReference() { // from class: com.yandex.div.core.j
                @Override // com.yandex.div.core.DivPreloader.PreloadReference
                public final void cancel() {
                    DivPreloader.PreloadReference.Companion.m120054b();
                }
            };

            private Companion() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m120054b() {
            }

            /* JADX INFO: renamed from: c */
            public final PreloadReference m120055c() {
                return EMPTY;
            }
        }

        void cancel();
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020(2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$PreloadVisitor;", "Lcom/yandex/div/internal/core/DivVisitor;", "", "Lcom/yandex/div/core/DivPreloader$DownloadCallback;", "downloadCallback", "Lcom/yandex/div/core/DivPreloader$Callback;", "callback", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "<init>", "(Lcom/yandex/div/core/DivPreloader;Lcom/yandex/div/core/DivPreloader$DownloadCallback;Lcom/yandex/div/core/DivPreloader$Callback;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/DivPreloader$Ticket;", "v", "(Lcom/yandex/div2/Div;)Lcom/yandex/div/core/DivPreloader$Ticket;", "data", "u", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Container;", "w", "(Lcom/yandex/div2/Div$Container;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Grid;", "z", "(Lcom/yandex/div2/Div$Grid;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Gallery;", "y", "(Lcom/yandex/div2/Div$Gallery;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Pager;", "A", "(Lcom/yandex/div2/Div$Pager;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Tabs;", "C", "(Lcom/yandex/div2/Div$Tabs;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$State;", "B", "(Lcom/yandex/div2/Div$State;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Custom;", "x", "(Lcom/yandex/div2/Div$Custom;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Video;", "D", "(Lcom/yandex/div2/Div$Video;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/DivPreloader$DownloadCallback;", "c", "Lcom/yandex/div/core/DivPreloader$Callback;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Lcom/yandex/div/core/DivPreloader$TicketImpl;", "f", "Lcom/yandex/div/core/DivPreloader$TicketImpl;", "ticket", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private final class PreloadVisitor extends DivVisitor<Unit> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final DownloadCallback downloadCallback;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Callback callback;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final ExpressionResolver resolver;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final TicketImpl ticket;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ DivPreloader f131815g;

        public PreloadVisitor(DivPreloader divPreloader, DownloadCallback downloadCallback, Callback callback, ExpressionResolver resolver) {
            Intrinsics.m151744j(downloadCallback, "downloadCallback");
            Intrinsics.m151744j(callback, "callback");
            Intrinsics.m151744j(resolver, "resolver");
            this.f131815g = divPreloader;
            this.downloadCallback = downloadCallback;
            this.callback = callback;
            this.resolver = resolver;
            this.ticket = new TicketImpl();
        }

        /* JADX INFO: renamed from: A */
        protected void m120056A(Div.Pager data, ExpressionResolver resolver) {
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123263e(data.getValue(), resolver)) {
                m123287t(divItemBuilderResult.getDiv(), divItemBuilderResult.getExpressionResolver());
            }
            m120069u(data, resolver);
        }

        /* JADX INFO: renamed from: B */
        protected void m120057B(Div.State data, ExpressionResolver resolver) {
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            Iterator it = data.getValue().states.iterator();
            while (it.hasNext()) {
                Div div = ((DivState.State) it.next()).div;
                if (div != null) {
                    m123287t(div, resolver);
                }
            }
            m120069u(data, resolver);
        }

        /* JADX INFO: renamed from: C */
        protected void m120058C(Div.Tabs data, ExpressionResolver resolver) {
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            Iterator it = data.getValue().items.iterator();
            while (it.hasNext()) {
                m123287t(((DivTabs.Item) it.next()).div, resolver);
            }
            m120069u(data, resolver);
        }

        /* JADX INFO: renamed from: D */
        protected void m120059D(Div.Video data, ExpressionResolver resolver) {
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            m120069u(data, resolver);
            if (((Boolean) data.getValue().preloadRequired.mo124184c(resolver)).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                Iterator it = data.getValue().videoSources.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DivVideoSource) it.next()).url.mo124184c(resolver));
                }
                this.ticket.m120077b(this.f131815g.videoPreloader.mo120533a(arrayList));
            }
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo120060a(Div div, ExpressionResolver expressionResolver) {
            m120069u(div, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ Object mo120061b(Div.Container container, ExpressionResolver expressionResolver) {
            m120071w(container, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ Object mo120062d(Div.Custom custom, ExpressionResolver expressionResolver) {
            m120072x(custom, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Object mo120063e(Div.Gallery gallery, ExpressionResolver expressionResolver) {
            m120073y(gallery, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ Object mo120064h(Div.Grid grid, ExpressionResolver expressionResolver) {
            m120074z(grid, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ Object mo120065l(Div.Pager pager, ExpressionResolver expressionResolver) {
            m120056A(pager, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: p */
        public /* bridge */ /* synthetic */ Object mo120066p(Div.State state, ExpressionResolver expressionResolver) {
            m120057B(state, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: q */
        public /* bridge */ /* synthetic */ Object mo120067q(Div.Tabs tabs, ExpressionResolver expressionResolver) {
            m120058C(tabs, expressionResolver);
            return Unit.f175455a;
        }

        @Override // com.yandex.div.internal.core.DivVisitor
        /* JADX INFO: renamed from: s */
        public /* bridge */ /* synthetic */ Object mo120068s(Div.Video video, ExpressionResolver expressionResolver) {
            m120059D(video, expressionResolver);
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: u */
        protected void m120069u(Div data, ExpressionResolver resolver) {
            List listM121065c;
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            DivImagePreloader divImagePreloader = this.f131815g.imagePreloader;
            if (divImagePreloader != null && (listM121065c = divImagePreloader.m121065c(data, resolver, this.downloadCallback)) != null) {
                Iterator it = listM121065c.iterator();
                while (it.hasNext()) {
                    this.ticket.m120076a((LoadReference) it.next());
                }
            }
            this.f131815g.extensionController.m120508d(data.m124531d(), resolver);
        }

        /* JADX INFO: renamed from: v */
        public final Ticket m120070v(Div div) {
            Intrinsics.m151744j(div, "div");
            m123287t(div, this.resolver);
            return this.ticket;
        }

        /* JADX INFO: renamed from: w */
        protected void m120071w(Div.Container data, ExpressionResolver resolver) {
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123261c(data.getValue(), resolver)) {
                m123287t(divItemBuilderResult.getDiv(), divItemBuilderResult.getExpressionResolver());
            }
            m120069u(data, resolver);
        }

        /* JADX INFO: renamed from: x */
        protected void m120072x(Div.Custom data, ExpressionResolver resolver) {
            PreloadReference preloadReferencePreload;
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            List list = data.getValue().items;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m123287t((Div) it.next(), resolver);
                }
            }
            DivCustomViewAdapter divCustomViewAdapter = this.f131815g.customViewAdapter;
            if (divCustomViewAdapter != null && (preloadReferencePreload = divCustomViewAdapter.preload(data.getValue(), this.callback)) != null) {
                this.ticket.m120077b(preloadReferencePreload);
            }
            this.ticket.m120077b(this.f131815g.customContainerViewAdapter.preload(data.getValue(), this.callback));
            m120069u(data, resolver);
        }

        /* JADX INFO: renamed from: y */
        protected void m120073y(Div.Gallery data, ExpressionResolver resolver) {
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123262d(data.getValue(), resolver)) {
                m123287t(divItemBuilderResult.getDiv(), divItemBuilderResult.getExpressionResolver());
            }
            m120069u(data, resolver);
        }

        /* JADX INFO: renamed from: z */
        protected void m120074z(Div.Grid data, ExpressionResolver resolver) {
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(resolver, "resolver");
            Iterator it = DivCollectionExtensionsKt.m123272n(data.getValue()).iterator();
            while (it.hasNext()) {
                m123287t((Div) it.next(), resolver);
            }
            m120069u(data, resolver);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$Ticket;", "", "cancel", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface Ticket {
        void cancel();
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/DivPreloader$TicketImpl;", "Lcom/yandex/div/core/DivPreloader$Ticket;", "<init>", "()V", "Lcom/yandex/div/core/images/LoadReference;", "Lcom/yandex/div/core/DivPreloader$PreloadReference;", "c", "(Lcom/yandex/div/core/images/LoadReference;)Lcom/yandex/div/core/DivPreloader$PreloadReference;", "reference", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/DivPreloader$PreloadReference;)V", "a", "(Lcom/yandex/div/core/images/LoadReference;)V", "cancel", "", "Ljava/util/List;", "getRefs", "()Ljava/util/List;", "refs", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private static final class TicketImpl implements Ticket {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List refs = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final PreloadReference m120075c(final LoadReference loadReference) {
            return new PreloadReference() { // from class: com.yandex.div.core.DivPreloader$TicketImpl$toPreloadReference$1
                @Override // com.yandex.div.core.DivPreloader.PreloadReference
                public void cancel() {
                    loadReference.cancel();
                }
            };
        }

        /* JADX INFO: renamed from: a */
        public final void m120076a(LoadReference reference) {
            Intrinsics.m151744j(reference, "reference");
            this.refs.add(m120075c(reference));
        }

        /* JADX INFO: renamed from: b */
        public final void m120077b(PreloadReference reference) {
            Intrinsics.m151744j(reference, "reference");
            this.refs.add(reference);
        }

        @Override // com.yandex.div.core.DivPreloader.Ticket
        public void cancel() {
            Iterator it = this.refs.iterator();
            while (it.hasNext()) {
                ((PreloadReference) it.next()).cancel();
            }
        }
    }

    public DivPreloader(DivImagePreloader divImagePreloader, DivCustomViewAdapter divCustomViewAdapter, DivCustomContainerViewAdapter customContainerViewAdapter, DivExtensionController extensionController, DivPlayerPreloader videoPreloader) {
        Intrinsics.m151744j(customContainerViewAdapter, "customContainerViewAdapter");
        Intrinsics.m151744j(extensionController, "extensionController");
        Intrinsics.m151744j(videoPreloader, "videoPreloader");
        this.imagePreloader = divImagePreloader;
        this.customViewAdapter = divCustomViewAdapter;
        this.customContainerViewAdapter = customContainerViewAdapter;
        this.extensionController = extensionController;
        this.videoPreloader = videoPreloader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m120038b(boolean z2) {
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Ticket m120044i(DivPreloader divPreloader, Div div, ExpressionResolver expressionResolver, Callback callback, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preload");
        }
        if ((i3 & 4) != 0) {
            callback = f131798g;
        }
        return divPreloader.m120045h(div, expressionResolver, callback);
    }

    /* JADX INFO: renamed from: h */
    public Ticket m120045h(Div div, ExpressionResolver resolver, Callback callback) {
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        DownloadCallback downloadCallback = new DownloadCallback(callback);
        Ticket ticketM120070v = new PreloadVisitor(this, downloadCallback, callback, resolver).m120070v(div);
        downloadCallback.m120051e();
        return ticketM120070v;
    }
}
