package com.kursx.smartbook.shared;

import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.FileSystemStateManager$rememberFilesState$1", m151441f = "FileSystemStateManager.kt", m151442l = {}, m151443m = "invokeSuspend")
final class FileSystemStateManager$rememberFilesState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f117322l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FileSystemStateManager f117323m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileSystemStateManager$rememberFilesState$1(FileSystemStateManager fileSystemStateManager, Continuation continuation) {
        super(2, continuation);
        this.f117323m = fileSystemStateManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileSystemStateManager$rememberFilesState$1(this.f117323m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FileSystemStateManager$rememberFilesState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listN;
        IntrinsicsKt.m151432f();
        if (this.f117322l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.ResultKt.m150695b(obj);
        FileSystemStateManager fileSystemStateManager = this.f117323m;
        File[] fileArrListFiles = new File(this.f117323m.prefs.m104946g(FileSystemStateManager.INSTANCE.m108288a())).listFiles();
        if (fileArrListFiles == null || (listN = ArraysKt.m151013y1(fileArrListFiles)) == null) {
            listN = CollectionsKt.m151042n();
        }
        fileSystemStateManager.startFiles = listN;
        return Unit.f175455a;
    }
}
