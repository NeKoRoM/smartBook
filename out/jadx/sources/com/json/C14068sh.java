package com.json;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.sh */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/sh;", "Lcom/ironsource/au;", "", "a", "Lcom/ironsource/uk;", "Lcom/ironsource/uk;", "loadTaskConfig", "<init>", "(Lcom/ironsource/uk;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14068sh implements InterfaceC13301au {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final LoadTaskConfig loadTaskConfig;

    /* JADX INFO: renamed from: com.ironsource.sh$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "()Lcom/ironsource/mediationsdk/logger/IronSourceError;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<IronSourceError> {

        /* JADX INFO: renamed from: a */
        public static final a f103572a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IronSourceError invoke() {
            return C13547hb.f100549a.m95122b("Load task config is null");
        }
    }

    public C14068sh(@Nullable LoadTaskConfig loadTaskConfig) {
        this.loadTaskConfig = loadTaskConfig;
    }

    @Override // com.json.InterfaceC13301au
    /* JADX INFO: renamed from: a */
    public void mo93603a() {
        mo93604a(this.loadTaskConfig != null, a.f103572a);
    }

    @Override // com.json.InterfaceC13301au
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo93604a(boolean z2, Function0 function0) {
        AbstractC13302av.m93605a(this, z2, function0);
    }
}
