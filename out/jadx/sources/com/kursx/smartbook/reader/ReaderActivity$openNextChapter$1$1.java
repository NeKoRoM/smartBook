package com.kursx.smartbook.reader;

import android.content.Intent;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$openNextChapter$1$1", m151441f = "ReaderActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ReaderActivity$openNextChapter$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112949l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReaderActivity f112950m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ChapterModel f112951n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ List f112952o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReaderActivity$openNextChapter$1$1(ReaderActivity readerActivity, ChapterModel chapterModel, List list, Continuation continuation) {
        super(2, continuation);
        this.f112950m = readerActivity;
        this.f112951n = chapterModel;
        this.f112952o = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReaderActivity$openNextChapter$1$1(this.f112950m, this.f112951n, this.f112952o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderActivity$openNextChapter$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f112949l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Intent intent = new Intent(this.f112950m, (Class<?>) ReaderActivity.class);
        intent.putExtra("BOOKMARK_EXTRA", BookmarksDao.DefaultImpls.m101423a(this.f112950m.m105103W0().getBookmarksDao(), this.f112951n.getBookEntity().getFilename(), StringUtil.f107087a.m101060c(this.f112952o, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH), 0L, 4, null).getId());
        this.f112950m.finish();
        this.f112950m.startActivity(intent);
        return Unit.f175455a;
    }
}
