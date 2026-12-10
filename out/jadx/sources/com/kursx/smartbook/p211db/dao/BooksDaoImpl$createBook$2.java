package com.kursx.smartbook.p211db.dao;

import com.google.gson.Gson;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.C15665SB;
import com.kursx.smartbook.shared.model.Chapter;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.kursx.smartbook.shared.model.Lang;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/BookEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.BooksDaoImpl$createBook$2", m151441f = "BooksDaoImpl.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class BooksDaoImpl$createBook$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BookEntity>, Object> {

    /* JADX INFO: renamed from: l */
    int f107821l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BooksDaoImpl f107822m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C15665SB f107823n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BooksDaoImpl$createBook$2(BooksDaoImpl booksDaoImpl, C15665SB c15665sb, Continuation continuation) {
        super(2, continuation);
        this.f107822m = booksDaoImpl;
        this.f107823n = c15665sb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BooksDaoImpl$createBook$2(this.f107822m, this.f107823n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BooksDaoImpl$createBook$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107821l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BookEntity bookEntityMo101436b = this.f107822m.mo101436b(this.f107823n.getFilename());
        objectRef.f175969b = bookEntityMo101436b;
        if (bookEntityMo101436b == null) {
            Direction directionM108860a = this.f107823n.m108860a();
            ArrayList arrayList = new ArrayList();
            Iterable chapters = this.f107823n.getChapters();
            if (chapters == null) {
                chapters = CollectionsKt.m151042n();
            }
            Iterator it = chapters.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                arrayList.add(new ChapterConfig((Chapter) it.next(), i3));
                i3++;
            }
            String config = this.f107823n.getConfig();
            if (config == null) {
                config = new Gson().m87090v(new BookConfig(arrayList));
            }
            String str = config;
            String from = directionM108860a.getFrom();
            String name = this.f107823n.getName();
            String author = this.f107823n.getAuthor();
            String filename = this.f107823n.getFilename();
            Intrinsics.m151741g(str);
            BookEntity bookEntity = new BookEntity(from, name, author, filename, str, null, 32, null);
            objectRef.f175969b = bookEntity;
            bookEntity.m101685R(this.f107823n.getHash());
            ((BookEntity) objectRef.f175969b).m101688U(this.f107823n.getLevel());
            ((BookEntity) objectRef.f175969b).m101695a0(directionM108860a.getTo());
            ((BookEntity) objectRef.f175969b).m101693Z(this.f107823n.m108881w());
            ((BookEntity) objectRef.f175969b).m101691X(this.f107823n.getPremium());
            ((BookEntity) objectRef.f175969b).m101699c0(this.f107823n.getVersion());
            ((BookEntity) objectRef.f175969b).m101701d0(this.f107823n.getIsWrapped());
            BookEntity bookEntity2 = (BookEntity) objectRef.f175969b;
            List listM108868i = this.f107823n.m108868i();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM108868i, 10));
            Iterator it2 = listM108868i.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new LangEntity((Lang) it2.next(), (BookEntity) objectRef.f175969b));
            }
            bookEntity2.m101686S(arrayList2);
            this.f107822m.mo101449o((BookEntity) objectRef.f175969b);
        }
        return objectRef.f175969b;
    }
}
