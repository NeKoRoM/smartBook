package org.koin.core.definition;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.module.KoinDslMarker;
import org.koin.core.module.Module;

/* JADX INFO: loaded from: classes8.dex */
@KoinDslMarker
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lorg/koin/core/definition/KoinDefinition;", "R", "", "Lorg/koin/core/module/Module;", "module", "Lorg/koin/core/instance/InstanceFactory;", "factory", "<init>", "(Lorg/koin/core/module/Module;Lorg/koin/core/instance/InstanceFactory;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lorg/koin/core/module/Module;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/koin/core/module/Module;", "Lorg/koin/core/instance/InstanceFactory;", "()Lorg/koin/core/instance/InstanceFactory;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final /* data */ class KoinDefinition<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Module module;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final InstanceFactory factory;

    public KoinDefinition(Module module, InstanceFactory factory) {
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(factory, "factory");
        this.module = module;
        this.factory = factory;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final InstanceFactory getFactory() {
        return this.factory;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Module getModule() {
        return this.module;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KoinDefinition)) {
            return false;
        }
        KoinDefinition koinDefinition = (KoinDefinition) other;
        return Intrinsics.m151739e(this.module, koinDefinition.module) && Intrinsics.m151739e(this.factory, koinDefinition.factory);
    }

    public int hashCode() {
        return (this.module.hashCode() * 31) + this.factory.hashCode();
    }

    public String toString() {
        return "KoinDefinition(module=" + this.module + ", factory=" + this.factory + ')';
    }
}
