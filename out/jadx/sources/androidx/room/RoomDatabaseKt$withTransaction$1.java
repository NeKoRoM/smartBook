package androidx.room;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.room.RoomDatabaseKt", m151441f = "RoomDatabaseExt.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT, IronSourceConstants.SET_USER_ID}, m151443m = "withTransaction")
final class RoomDatabaseKt$withTransaction$1<R> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f47234l;

    /* JADX INFO: renamed from: m */
    Object f47235m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f47236n;

    /* JADX INFO: renamed from: o */
    int f47237o;

    RoomDatabaseKt$withTransaction$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f47236n = obj;
        this.f47237o |= Integer.MIN_VALUE;
        return RoomDatabaseKt.m40566d(null, null, this);
    }
}
