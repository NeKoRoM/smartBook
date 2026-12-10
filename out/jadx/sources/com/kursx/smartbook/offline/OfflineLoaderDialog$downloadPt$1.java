package com.kursx.smartbook.offline;

import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u0014 \u0003*\t\u0018\u00010\u0001¢\u0006\u0002\b\u00020\u0001¢\u0006\u0002\b\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "kotlin.jvm.PlatformType", "callback", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineLoaderDialog$downloadPt$1", m151441f = "OfflineLoaderDialog.kt", m151442l = {}, m151443m = "invokeSuspend")
final class OfflineLoaderDialog$downloadPt$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f111622l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f111623m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OfflineLoaderDialog f111624n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineLoaderDialog$downloadPt$1(OfflineLoaderDialog offlineLoaderDialog, Continuation continuation) {
        super(2, continuation);
        this.f111624n = offlineLoaderDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OfflineLoaderDialog$downloadPt$1 offlineLoaderDialog$downloadPt$1 = new OfflineLoaderDialog$downloadPt$1(this.f111624n, continuation);
        offlineLoaderDialog$downloadPt$1.f111623m = obj;
        return offlineLoaderDialog$downloadPt$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((OfflineLoaderDialog$downloadPt$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        IntrinsicsKt.m151432f();
        if (this.f111622l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Function1 function1 = (Function1) this.f111623m;
        try {
            Files.f118226a.m108812e(new File(this.f111624n.m104287E0().m101111f(this.f111624n.m104282y0().m101713r()), "pt"));
            File file = new File(this.f111624n.m104287E0().m101111f(this.f111624n.m104282y0().m101713r()), "pt.pt");
            File parentFile = file.getParentFile();
            if (!this.f111624n.m104298Q0().mo106076d(this.f111624n.m104282y0(), StringExtensionsKt.m108765d("Apt"), file, function1) || parentFile == null) {
                string = this.f111624n.getString(com.kursx.smartbook.shared.R.string.f117566L7);
            } else {
                ZipFile zipFile = new ZipFile(file);
                zipFile.m161202n(ExtensionsKt.m108733e());
                zipFile.m161195f(parentFile.getAbsolutePath());
                file.delete();
                this.f111624n.m104282y0().m101690W(Boxing.m151433a(true));
                this.f111624n.m104306z0().getBooksDao().mo101438d(this.f111624n.m104282y0());
                string = this.f111624n.getString(com.kursx.smartbook.shared.R.string.f117711b7);
            }
            return string;
        } catch (IOException e3) {
            return e3.getLocalizedMessage();
        } catch (ZipException e4) {
            return e4.getLocalizedMessage();
        }
    }
}
