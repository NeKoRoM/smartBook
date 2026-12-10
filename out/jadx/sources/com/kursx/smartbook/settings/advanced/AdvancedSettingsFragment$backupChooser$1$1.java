package com.kursx.smartbook.settings.advanced;

import android.content.Context;
import android.net.Uri;
import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.ContentManager;
import com.kursx.smartbook.settings.p222vm.event.AdvancedSettingsEvent;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$backupChooser$1$1", m151441f = "AdvancedSettingsFragment.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_AC3}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AdvancedSettingsFragment$backupChooser$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115702l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Uri f115703m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AdvancedSettingsFragment f115704n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdvancedSettingsFragment$backupChooser$1$1(Uri uri, AdvancedSettingsFragment advancedSettingsFragment, Continuation continuation) {
        super(2, continuation);
        this.f115703m = uri;
        this.f115704n = advancedSettingsFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final File m106953i(AdvancedSettingsFragment advancedSettingsFragment, String str) {
        File file = new File(advancedSettingsFragment.m106944h0().m101092j(), str);
        file.delete();
        return file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AdvancedSettingsFragment$backupChooser$1$1(this.f115703m, this.f115704n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AdvancedSettingsFragment$backupChooser$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115702l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ContentManager contentManager = ContentManager.f107101a;
            Uri uri = this.f115703m;
            Context contextRequireContext = this.f115704n.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            final AdvancedSettingsFragment advancedSettingsFragment = this.f115704n;
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.settings.advanced.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AdvancedSettingsFragment$backupChooser$1$1.m106953i(advancedSettingsFragment, (String) obj2);
                }
            };
            this.f115702l = 1;
            obj = contentManager.m101081c(uri, contextRequireContext, function1, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        File file = (File) obj;
        if (file != null) {
            AdvancedSettingsFragment advancedSettingsFragment2 = this.f115704n;
            String name = file.getName();
            Intrinsics.m151743i(name, "getName(...)");
            if (StringsKt.m157980z(name, FileExtension.BACKUP.getValue(), false, 2, null)) {
                advancedSettingsFragment2.m106936p0().m108184l(new AdvancedSettingsEvent.ProcessBackup(file));
            } else {
                Context contextRequireContext2 = advancedSettingsFragment2.requireContext();
                Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                ContextExtensionsKt.m101034f(contextRequireContext2, "Not a *.sbackup file", 0, 2, null);
                MaterialDialog materialDialog = advancedSettingsFragment2.waitingDialog;
                if (materialDialog != null) {
                    materialDialog.dismiss();
                }
            }
        }
        return Unit.f175455a;
    }
}
