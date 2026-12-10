package com.yandex.div.core.view2.errors;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.R;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/errors/DetailsViewGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onCloseAction", "onCopyAction", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "c", "Landroidx/appcompat/widget/AppCompatTextView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/appcompat/widget/AppCompatTextView;", "errorsOutput", "", "value", "getText", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "text", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SuppressLint({"ViewConstructor"})
final class DetailsViewGroup extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 onCloseAction;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function0 onCopyAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AppCompatTextView errorsOutput;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailsViewGroup(Context context, Function0 onCloseAction, Function0 onCopyAction) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(onCloseAction, "onCloseAction");
        Intrinsics.m151744j(onCopyAction, "onCopyAction");
        this.onCloseAction = onCloseAction;
        this.onCopyAction = onCopyAction;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setTextColor(-1);
        appCompatTextView.setGravity(3);
        this.errorsOutput = appCompatTextView;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        int iM121327I = BaseDivViewExtensionsKt.m121327I(8, displayMetrics);
        setPadding(iM121327I, iM121327I, iM121327I, iM121327I);
        setOrientation(0);
        setBackgroundColor(Color.argb(186, 0, 0, 0));
        setElevation(getResources().getDimension(R.dimen.f131601c));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(0, 0, iM121327I, 0);
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(android.R.drawable.ic_menu_close_clear_cancel);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.div.core.view2.errors.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DetailsViewGroup.m122370c(this.f134076b, view);
            }
        });
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(android.R.drawable.ic_menu_save);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.div.core.view2.errors.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DetailsViewGroup.m122371d(this.f134077b, view);
            }
        });
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(-2, -2));
        DisplayMetrics displayMetrics2 = getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics2, "resources.displayMetrics");
        addView(linearLayout, new LinearLayout.LayoutParams(BaseDivViewExtensionsKt.m121327I(32, displayMetrics2), -2));
        addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m122370c(DetailsViewGroup this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.onCloseAction.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m122371d(DetailsViewGroup this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.onCopyAction.invoke();
    }

    /* JADX INFO: renamed from: e */
    public final void m122372e(String value) {
        Intrinsics.m151744j(value, "value");
        this.errorsOutput.setText(value);
    }
}
