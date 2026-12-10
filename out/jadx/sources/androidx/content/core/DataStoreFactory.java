package androidx.content.core;

import androidx.content.core.handlers.NoOpCorruptionHandler;
import androidx.content.core.handlers.ReplaceFileCorruptionHandler;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Landroidx/datastore/core/DataStoreFactory;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/datastore/core/Serializer;", "serializer", "Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;", "corruptionHandler", "", "Landroidx/datastore/core/DataMigration;", "migrations", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/DataStore;", "a", "(Landroidx/datastore/core/Serializer;Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)Landroidx/datastore/core/DataStore;", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DataStoreFactory {

    /* JADX INFO: renamed from: a */
    public static final DataStoreFactory f36390a = new DataStoreFactory();

    private DataStoreFactory() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DataStore m28964b(DataStoreFactory dataStoreFactory, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, CoroutineScope coroutineScope, Function0 function0, int i3, Object obj) {
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler2 = (i3 & 2) != 0 ? null : replaceFileCorruptionHandler;
        if ((i3 & 4) != 0) {
            list = CollectionsKt.m151042n();
        }
        List list2 = list;
        if ((i3 & 8) != 0) {
            coroutineScope = CoroutineScopeKt.m158407a(Dispatchers.m158454b().plus(SupervisorKt.m158647b(null, 1, null)));
        }
        return dataStoreFactory.m28965a(serializer, replaceFileCorruptionHandler2, list2, coroutineScope, function0);
    }

    /* JADX INFO: renamed from: a */
    public final DataStore m28965a(Serializer serializer, ReplaceFileCorruptionHandler corruptionHandler, List migrations, CoroutineScope scope, Function0 produceFile) {
        Intrinsics.m151744j(serializer, "serializer");
        Intrinsics.m151744j(migrations, "migrations");
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(produceFile, "produceFile");
        CorruptionHandler noOpCorruptionHandler = corruptionHandler;
        if (corruptionHandler == null) {
            noOpCorruptionHandler = new NoOpCorruptionHandler();
        }
        return new SingleProcessDataStore(produceFile, serializer, CollectionsKt.m151033e(DataMigrationInitializer.INSTANCE.m28960b(migrations)), noOpCorruptionHandler, scope);
    }
}
