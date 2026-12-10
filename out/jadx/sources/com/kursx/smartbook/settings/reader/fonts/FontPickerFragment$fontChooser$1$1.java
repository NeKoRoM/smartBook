package com.kursx.smartbook.settings.reader.fonts;

import android.content.Context;
import android.net.Uri;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.ContentManager;
import com.kursx.smartbook.shared.R;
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
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.reader.fonts.FontPickerFragment$fontChooser$1$1", m151441f = "FontPickerFragment.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
final class FontPickerFragment$fontChooser$1$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f116542l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Uri f116543m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FontPickerFragment f116544n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontPickerFragment$fontChooser$1$1(Uri uri, FontPickerFragment fontPickerFragment, Continuation continuation) {
        super(2, continuation);
        this.f116543m = uri;
        this.f116544n = fontPickerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final File m107683k(FontPickerFragment fontPickerFragment, String str) {
        if (StringsKt.m157980z(str, FileExtension.TTF.getValue(), false, 2, null)) {
            return new File(fontPickerFragment.m107679a0().getFontsDir(), str);
        }
        throw new IllegalArgumentException("Not a *.ttf file");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FontPickerFragment$fontChooser$1$1(this.f116543m, this.f116544n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((FontPickerFragment$fontChooser$1$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116542l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ContentManager contentManager = ContentManager.f107101a;
            Uri uri = this.f116543m;
            Context contextRequireContext = this.f116544n.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            final FontPickerFragment fontPickerFragment = this.f116544n;
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.settings.reader.fonts.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FontPickerFragment$fontChooser$1$1.m107683k(fontPickerFragment, (String) obj2);
                }
            };
            this.f116542l = 1;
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
            return file;
        }
        throw new IllegalArgumentException(this.f116544n.getString(R.string.f117685Z0));
    }
}
