package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ironsourceads.AdSize;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.x6 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/x6;", "Lcom/ironsource/au;", "", "a", "Lcom/ironsource/uk;", "Lcom/ironsource/uk;", "loadTaskConfig", "Lcom/unity3d/ironsourceads/AdSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/ironsourceads/AdSize;", "size", "<init>", "(Lcom/ironsource/uk;Lcom/unity3d/ironsourceads/AdSize;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14242x6 implements InterfaceC13301au {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final LoadTaskConfig loadTaskConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final AdSize size;

    /* JADX INFO: renamed from: com.ironsource.x6$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "()Lcom/ironsource/mediationsdk/logger/IronSourceError;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<IronSourceError> {

        /* JADX INFO: renamed from: a */
        public static final a f104543a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C13547hb.f100549a.m95119a("Load task config is null");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.x6$b */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "()Lcom/ironsource/mediationsdk/logger/IronSourceError;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<IronSourceError> {

        /* JADX INFO: renamed from: a */
        public static final b f104544a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C13547hb.f100549a.m95135l();
        }
    }

    public C14242x6(@Nullable LoadTaskConfig loadTaskConfig, @Nullable AdSize adSize) {
        this.loadTaskConfig = loadTaskConfig;
        this.size = adSize;
    }

    @Override // com.json.InterfaceC13301au
    /* JADX INFO: renamed from: a */
    public void mo93603a() {
        mo93604a(this.loadTaskConfig != null, a.f104543a);
        mo93604a(this.size != null, b.f104544a);
    }

    @Override // com.json.InterfaceC13301au
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo93604a(boolean z2, Function0 function0) {
        AbstractC13302av.m93605a(this, z2, function0);
    }
}
