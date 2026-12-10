package com.kursx.smartbook.chapters;

import android.text.TextUtils;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersActivity$refresh$2", m151441f = "ChaptersActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ChaptersActivity$refresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106690l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ChaptersActivity f106691m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f106692n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChaptersActivity$refresh$2(ChaptersActivity chaptersActivity, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f106691m = chaptersActivity;
        this.f106692n = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChaptersActivity$refresh$2(this.f106691m, this.f106692n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChaptersActivity$refresh$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object next;
        IntrinsicsKt.m151432f();
        if (this.f106690l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        ArrayList arrayList2 = this.f106691m.chaptersPath;
        if (arrayList2 == null) {
            Intrinsics.m151734B("chaptersPath");
            arrayList = null;
        } else {
            arrayList = arrayList2;
        }
        String str = CollectionsKt.m151091E0(arrayList, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        List listMo101409d = this.f106691m.m100788M0().getBookmarksDao().mo101409d(this.f106692n);
        List listMo101417l = this.f106691m.m100788M0().getBookmarksDao().mo101417l(this.f106692n);
        ChaptersAdapter chaptersAdapterM100785J0 = this.f106691m.m100785J0();
        List list = listMo101409d;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Bookmark) it.next()).getChapterPath());
        }
        chaptersAdapterM100785J0.m100836q(CollectionsKt.m151133m1(arrayList3));
        ChaptersAdapter chaptersAdapterM100785J1 = this.f106691m.m100785J0();
        List list2 = listMo101417l;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Bookmark) it2.next()).getChapterPath());
        }
        chaptersAdapterM100785J1.m100837r(CollectionsKt.m151133m1(arrayList4));
        List listT0 = CollectionsKt.m151106T0(listMo101417l, list);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listT0) {
            Bookmark bookmark = (Bookmark) obj2;
            if (TextUtils.isDigitsOnly(bookmark.getChapterPath()) || StringsKt.m157971R(bookmark.getChapterPath(), str, false, 2, null)) {
                if (TextUtils.isDigitsOnly(StringsKt.m157963J(bookmark.getChapterPath(), str, "", false, 4, null))) {
                    arrayList5.add(obj2);
                }
            }
        }
        Iterator it3 = arrayList5.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long time = ((Bookmark) next).getTime();
                do {
                    Object next2 = it3.next();
                    long time2 = ((Bookmark) next2).getTime();
                    if (time < time2) {
                        next = next2;
                        time = time2;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        Bookmark bookmark2 = (Bookmark) next;
        if (bookmark2 == null) {
            return null;
        }
        this.f106691m.m100785J0().m100835p(Integer.parseInt(StringsKt.m157963J(bookmark2.getChapterPath(), str, "", false, 4, null)));
        return Unit.f175455a;
    }
}
