package com.kursx.smartbook.books;

import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksActivity$initBooks$1", m151441f = "BooksActivity.kt", m151442l = {302, 311, 327, 331, 334}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class BooksActivity$initBooks$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106157l;

    /* JADX INFO: renamed from: m */
    Object f106158m;

    /* JADX INFO: renamed from: n */
    Object f106159n;

    /* JADX INFO: renamed from: o */
    Object f106160o;

    /* JADX INFO: renamed from: p */
    int f106161p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ BooksActivity f106162q;

    /* JADX INFO: renamed from: com.kursx.smartbook.books.BooksActivity$initBooks$1$2 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksActivity$initBooks$1$2", m151441f = "BooksActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C144382 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f106163l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ BooksActivity f106164m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ List f106165n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C144382(BooksActivity booksActivity, List list, Continuation continuation) {
            super(2, continuation);
            this.f106164m = booksActivity;
            this.f106165n = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C144382(this.f106164m, this.f106165n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C144382) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f106163l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f106164m.m100477R0().m100526m(ExtensionsKt.m108742n(this.f106165n));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.books.BooksActivity$initBooks$1$3 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksActivity$initBooks$1$3", m151441f = "BooksActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C144393 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f106166l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ BooksActivity f106167m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ BookItem f106168n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C144393(BooksActivity booksActivity, BookItem bookItem, Continuation continuation) {
            super(2, continuation);
            this.f106167m = booksActivity;
            this.f106168n = bookItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C144393(this.f106167m, this.f106168n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C144393) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f106166l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f106167m.mo100496y(this.f106168n.getBookEntity());
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BooksActivity$initBooks$1(BooksActivity booksActivity, Continuation continuation) {
        super(2, continuation);
        this.f106162q = booksActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BooksActivity$initBooks$1(this.f106162q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BooksActivity$initBooks$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x023a A[PHI: r3
      0x023a: PHI (r3v20 java.util.Iterator) = (r3v19 java.util.Iterator), (r3v21 java.util.Iterator) binds: [B:73:0x0229, B:80:0x0263] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0240  */
    /* JADX WARN: Code duplicated, block: B:78:0x025c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x0265  */
    /* JADX WARN: Code duplicated, block: B:83:0x027f  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a4 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x025a -> B:79:0x025d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.books.BooksActivity$initBooks$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
