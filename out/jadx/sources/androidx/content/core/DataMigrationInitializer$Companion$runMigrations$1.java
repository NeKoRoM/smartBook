package androidx.content.core;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.DataMigrationInitializer$Companion", m151441f = "DataMigrationInitializer.kt", m151442l = {42, IronSourceConstants.SET_NETWORK_DATA}, m151443m = "runMigrations")
final class DataMigrationInitializer$Companion$runMigrations$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36376l;

    /* JADX INFO: renamed from: m */
    Object f36377m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f36378n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DataMigrationInitializer.Companion f36379o;

    /* JADX INFO: renamed from: p */
    int f36380p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataMigrationInitializer$Companion$runMigrations$1(DataMigrationInitializer.Companion companion, Continuation continuation) {
        super(continuation);
        this.f36379o = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36378n = obj;
        this.f36380p |= Integer.MIN_VALUE;
        return this.f36379o.m28959c(null, null, this);
    }
}
