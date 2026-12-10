package com.kursx.smartbook;

import android.database.MatrixCursor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.ContentProvider$query$1$1", m151441f = "ContentProvider.kt", m151442l = {92, 105, 106}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ContentProvider$query$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f105145l;

    /* JADX INFO: renamed from: m */
    Object f105146m;

    /* JADX INFO: renamed from: n */
    Object f105147n;

    /* JADX INFO: renamed from: o */
    Object f105148o;

    /* JADX INFO: renamed from: p */
    Object f105149p;

    /* JADX INFO: renamed from: q */
    Object f105150q;

    /* JADX INFO: renamed from: r */
    Object f105151r;

    /* JADX INFO: renamed from: s */
    int f105152s;

    /* JADX INFO: renamed from: t */
    int f105153t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ ContentProvider f105154u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ MatrixCursor f105155v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContentProvider$query$1$1(ContentProvider contentProvider, MatrixCursor matrixCursor, Continuation continuation) {
        super(2, continuation);
        this.f105154u = contentProvider;
        this.f105155v = matrixCursor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ContentProvider$query$1$1(this.f105154u, this.f105155v, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ContentProvider$query$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0096  */
    /* JADX WARN: Code duplicated, block: B:20:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:21:0x010a  */
    /* JADX WARN: Code duplicated, block: B:24:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x014d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0156  */
    /* JADX WARN: Code duplicated, block: B:29:0x015b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0189 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x018a  */
    /* JADX WARN: Code duplicated, block: B:36:0x018f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0194  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x018a -> B:34:0x018b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.ContentProvider$query$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
