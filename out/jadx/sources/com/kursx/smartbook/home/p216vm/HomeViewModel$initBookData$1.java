package com.kursx.smartbook.home.p216vm;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.p211db.table.Bookmark;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$initBookData$1", m151441f = "HomeViewModel.kt", m151442l = {405, TTAdConstant.IMAGE_URL_CODE, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 420}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class HomeViewModel$initBookData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f110222l;

    /* JADX INFO: renamed from: m */
    Object f110223m;

    /* JADX INFO: renamed from: n */
    Object f110224n;

    /* JADX INFO: renamed from: o */
    Object f110225o;

    /* JADX INFO: renamed from: p */
    Object f110226p;

    /* JADX INFO: renamed from: q */
    Object f110227q;

    /* JADX INFO: renamed from: r */
    int f110228r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ HomeViewModel f110229s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$initBookData$1(HomeViewModel homeViewModel, Continuation continuation) {
        super(2, continuation);
        this.f110229s = homeViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final CharSequence m103497k(Bookmark bookmark) {
        return bookmark.getBookFilename();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final CharSequence m103498o(HomeAdapterItem.BookmarkItem bookmarkItem) {
        return bookmarkItem.getFilename();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$initBookData$1(this.f110229s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$initBookData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0141  */
    /* JADX WARN: Code duplicated, block: B:36:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0165  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0110 -> B:29:0x0111). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0165 -> B:38:0x0166). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.home.p216vm.HomeViewModel$initBookData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
