package com.kursx.smartbook;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.table.Bookmark;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/Bookmark;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.DeepLinkHandler$processDeepLink$bookmark$1", m151441f = "DeepLinkHandler.kt", m151442l = {68, IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
final class DeepLinkHandler$processDeepLink$bookmark$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bookmark>, Object> {

    /* JADX INFO: renamed from: l */
    int f105399l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ String f105400m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DeepLinkHandler f105401n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeepLinkHandler$processDeepLink$bookmark$1(String str, DeepLinkHandler deepLinkHandler, Continuation continuation) {
        super(2, continuation);
        this.f105400m = str;
        this.f105401n = deepLinkHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeepLinkHandler$processDeepLink$bookmark$1(this.f105400m, this.f105401n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DeepLinkHandler$processDeepLink$bookmark$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105399l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
                return (Bookmark) obj;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            return (Bookmark) CollectionsKt.m151152w0((List) obj);
        }
        ResultKt.m150695b(obj);
        if (this.f105400m == null) {
            BookmarksDao bookmarksDao = this.f105401n.bookmarksDao;
            this.f105399l = 2;
            obj = bookmarksDao.mo101407b(this);
            if (obj == objF) {
                return objF;
            }
            return (Bookmark) CollectionsKt.m151152w0((List) obj);
        }
        BookmarksDao bookmarksDao2 = this.f105401n.bookmarksDao;
        String str = this.f105400m;
        this.f105399l = 1;
        obj = bookmarksDao2.mo101411f(str, this);
        if (obj == objF) {
            return objF;
        }
        return (Bookmark) obj;
    }
}
