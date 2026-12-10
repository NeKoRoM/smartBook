package com.kursx.smartbook.shared;

import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.FileHeader;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.FileSystemStateManager$extractZip$2", m151441f = "FileSystemStateManager.kt", m151442l = {}, m151443m = "invokeSuspend")
final class FileSystemStateManager$extractZip$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f117319l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ File f117320m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DirectoriesManager f117321n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileSystemStateManager$extractZip$2(File file, DirectoriesManager directoriesManager, Continuation continuation) {
        super(2, continuation);
        this.f117320m = file;
        this.f117321n = directoriesManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileSystemStateManager$extractZip$2(this.f117320m, this.f117321n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FileSystemStateManager$extractZip$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.m151432f();
        if (this.f117319l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.ResultKt.m150695b(obj);
        ZipFile zipFile = new ZipFile(this.f117320m);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : zipFile.m161201l()) {
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type net.lingala.zip4j.model.FileHeader");
            FileHeader fileHeader = (FileHeader) obj2;
            String strM161349l = fileHeader.m161349l();
            Intrinsics.m151743i(strM161349l, "getFileName(...)");
            if (StringExtensionsKt.m108763b(strM161349l, FileExtension.FB2)) {
                arrayList.add(fileHeader.m161349l());
            }
        }
        File booksDirectory = this.f117321n.getBooksDirectory();
        StringUtil stringUtil = StringUtil.f107087a;
        String name = this.f117320m.getName();
        Intrinsics.m151743i(name, "getName(...)");
        File file = new File(booksDirectory, stringUtil.m101068k(name));
        file.mkdirs();
        if (arrayList.size() != 1) {
            zipFile.m161195f(file.getAbsolutePath());
            return file;
        }
        String str = (String) CollectionsKt.m151148u0(arrayList);
        zipFile.m161197h(str, file.getAbsolutePath());
        return new File(file, str);
    }
}
