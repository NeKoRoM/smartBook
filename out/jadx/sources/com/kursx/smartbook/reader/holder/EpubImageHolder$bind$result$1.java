package com.kursx.smartbook.reader.holder;

import android.content.res.Resources;
import com.kursx.fb2.Image;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import nl.siegmann.epublib.domain.Resource;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.EpubImageHolder$bind$result$1", m151441f = "EpubImageHolder.kt", m151442l = {}, m151443m = "invokeSuspend")
final class EpubImageHolder$bind$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends byte[]>>, Object> {

    /* JADX INFO: renamed from: l */
    int f113359l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Image f113360m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EpubImageHolder f113361n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpubImageHolder$bind$result$1(Image image, EpubImageHolder epubImageHolder, Continuation continuation) {
        super(2, continuation);
        this.f113360m = image;
        this.f113361n = epubImageHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EpubImageHolder$bind$result$1(this.f113360m, this.f113361n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EpubImageHolder$bind$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c3 A[Catch: IOException -> 0x00bd, OutOfMemoryError -> 0x00bf, TryCatch #2 {IOException -> 0x00bd, OutOfMemoryError -> 0x00bf, blocks: (B:29:0x00b8, B:35:0x00c3, B:36:0x00c8), top: B:44:0x00b8 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8 A[Catch: IOException -> 0x00bd, OutOfMemoryError -> 0x00bf, TRY_LEAVE, TryCatch #2 {IOException -> 0x00bd, OutOfMemoryError -> 0x00bf, blocks: (B:29:0x00b8, B:35:0x00c3, B:36:0x00c8), top: B:44:0x00b8 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bArrMo161769a;
        Object next;
        Object objM150685b;
        Object next2;
        String strM161793b;
        Resource resource;
        IntrinsicsKt.m151432f();
        if (this.f113359l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        String strM99298b = this.f113360m.m99298b();
        if (strM99298b == null) {
            strM99298b = "";
        }
        Collection collectionM161816k = this.f113361n.epubBook.m161746e().m161816k();
        Intrinsics.m151743i(collectionM161816k, "getAll(...)");
        Iterator it = collectionM161816k.iterator();
        do {
            bArrMo161769a = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            resource = (Resource) next;
            if (!Intrinsics.m151739e(resource.m161793b(), strM99298b)) {
                if (Intrinsics.m151739e("OEBPS/" + strM99298b, resource.m161793b())) {
                    break;
                }
            } else {
                break;
            }
        } while (!Intrinsics.m151739e(resource.m161793b(), StringsKt.m157963J(strM99298b, "../", "", false, 4, null)));
        Resource resource2 = (Resource) next;
        if (resource2 == null) {
            Collection collectionM161816k2 = this.f113361n.epubBook.m161746e().m161816k();
            Intrinsics.m151743i(collectionM161816k2, "getAll(...)");
            Iterator it2 = collectionM161816k2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                strM161793b = ((Resource) next2).m161793b();
                Intrinsics.m151743i(strM161793b, "getHref(...)");
            } while (!StringsKt.m157980z(strM161793b, strM99298b, false, 2, null));
            resource2 = (Resource) next2;
        }
        if (resource2 != null) {
            try {
                bArrMo161769a = resource2.mo161769a();
                if (bArrMo161769a != null) {
                    objM150685b = Result.m150685b(bArrMo161769a);
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    objM150685b = Result.m150685b(ResultKt.m150694a(new Resources.NotFoundException()));
                }
            } catch (IOException e3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(e3));
            } catch (OutOfMemoryError e4) {
                Result.Companion companion3 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(e4));
            }
        } else if (bArrMo161769a != null) {
            objM150685b = Result.m150685b(bArrMo161769a);
        } else {
            Result.Companion companion4 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(new Resources.NotFoundException()));
        }
        return Result.m150684a(objM150685b);
    }
}
