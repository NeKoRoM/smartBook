package com.kursx.smartbook.settings;

import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.files.Files;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.UnnecessaryFilesMigration$migrate$2", m151441f = "UnnecessaryFilesMigration.kt", m151442l = {22}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class UnnecessaryFilesMigration$migrate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f115537l;

    /* JADX INFO: renamed from: m */
    int f115538m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ UnnecessaryFilesMigration f115539n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UnnecessaryFilesMigration$migrate$2(UnnecessaryFilesMigration unnecessaryFilesMigration, Continuation continuation) {
        super(2, continuation);
        this.f115539n = unnecessaryFilesMigration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UnnecessaryFilesMigration$migrate$2(this.f115539n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((UnnecessaryFilesMigration$migrate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115538m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            List listMo101435a = this.f115539n.booksDao.mo101435a();
            BookStatisticsRepository bookStatisticsRepository = this.f115539n.bookStatisticsRepository;
            this.f115537l = listMo101435a;
            this.f115538m = 1;
            Object objM101556i = bookStatisticsRepository.m101556i(this);
            if (objM101556i == objF) {
                return objF;
            }
            list = listMo101435a;
            obj = objM101556i;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.f115537l;
            ResultKt.m150695b(obj);
        }
        List list2 = (List) obj;
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((BookEntity) it.next()).m101713r());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((BookEntity) it2.next()).getFilename());
        }
        String[] strArr = (String[]) ArraysKt.m150856K(new String[]{"books", "thumbnails", "fonts", "imgs", "sbt", "thumbnails", "fonts", "videos", "words"}, CollectionsKt.m151106T0(arrayList, arrayList2));
        File[] fileArrListFiles = this.f115539n.directoriesManager.m101089e().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        File[] fileArrListFiles2 = this.f115539n.directoriesManager.m101100r().listFiles();
        if (fileArrListFiles2 == null) {
            fileArrListFiles2 = new File[0];
        }
        for (File file : (File[]) ArraysKt.m150857L(fileArrListFiles, fileArrListFiles2)) {
            if (!ArraysKt.m150978h0(strArr, file.getName()) || list2.contains(file.getName())) {
                if (file.isDirectory()) {
                    Files files = Files.f118226a;
                    Intrinsics.m151741g(file);
                    files.m108811d(file);
                } else {
                    Boxing.m151433a(file.delete());
                }
            }
        }
        return Unit.f175455a;
    }
}
