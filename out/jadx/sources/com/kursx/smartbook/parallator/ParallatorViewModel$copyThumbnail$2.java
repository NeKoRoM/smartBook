package com.kursx.smartbook.parallator;

import android.content.Context;
import android.net.Uri;
import com.kursx.smartbook.common.files.ContentManager;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.parallator.ParallatorViewModel$copyThumbnail$2", m151441f = "ParallatorViewModel.kt", m151442l = {143}, m151443m = "invokeSuspend")
final class ParallatorViewModel$copyThumbnail$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f112381l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ParallatorViewModel f112382m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Context f112383n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ File f112384o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParallatorViewModel$copyThumbnail$2(ParallatorViewModel parallatorViewModel, Context context, File file, Continuation continuation) {
        super(2, continuation);
        this.f112382m = parallatorViewModel;
        this.f112383n = context;
        this.f112384o = file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final File m104848i(File file, String str) {
        return file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ParallatorViewModel$copyThumbnail$2(this.f112382m, this.f112383n, this.f112384o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParallatorViewModel$copyThumbnail$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112381l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Uri uri = (Uri) this.f112382m.getThumbnail().getValue();
                if (uri == null) {
                    return null;
                }
                Context context = this.f112383n;
                final File file = this.f112384o;
                ContentManager contentManager = ContentManager.f107101a;
                Function1 function1 = new Function1() { // from class: com.kursx.smartbook.parallator.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ParallatorViewModel$copyThumbnail$2.m104848i(file, (String) obj2);
                    }
                };
                this.f112381l = 1;
                obj = contentManager.m101081c(uri, context, function1, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return (File) obj;
        } catch (IOException e3) {
            e3.printStackTrace();
            return Unit.f175455a;
        }
    }
}
