package com.kursx.smartbook;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.Migrations$migration2$1", m151441f = "Migrations.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class Migrations$migration2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105513l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Migrations f105514m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Migrations$migration2$1(Migrations migrations, Continuation continuation) {
        super(2, continuation);
        this.f105514m = migrations;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Migrations$migration2$1(this.f105514m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Migrations$migration2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f105513l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        List<String> listO0 = StringsKt.m157995O0(((FirebaseRemoteConfig) this.f105514m.remoteConfig.get()).mo101051a("font"), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        Migrations migrations = this.f105514m;
        for (String str : listO0) {
            File file = new File(((DirectoriesManager) migrations.directoriesManager.get()).getFontsDir(), str);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            String strJ = StringsKt.m157963J(lowerCase, " ", "_", false, 4, null);
            new File(((DirectoriesManager) migrations.directoriesManager.get()).getFontsDir(), StringsKt.m157963J(str, ".ttf", "", false, 4, null)).delete();
            new File(((DirectoriesManager) migrations.directoriesManager.get()).getFontsDir(), str + ".ttf").delete();
            long length = file.length();
            if (130000 <= length && length < 138001) {
                file.delete();
            }
            if (StringsKt.m158007W(str, " ", false, 2, null)) {
                new File(((DirectoriesManager) migrations.directoriesManager.get()).getFontsDir(), strJ).delete();
                new File(((DirectoriesManager) migrations.directoriesManager.get()).getFontsDir(), StringsKt.m157963J(strJ, ".ttf", "", false, 4, null)).delete();
            }
        }
        return Unit.f175455a;
    }
}
