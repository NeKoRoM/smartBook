package com.kursx.smartbook.shared.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ!\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\"\u0010#R\u001b\u0010(\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010,R\u0011\u00100\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m150671d2 = {"Lcom/kursx/smartbook/shared/view/DropDown;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "", "defStyle", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/util/AttributeSet;I)V", "c", "()V", "", C13781a.f101799j, "setEnabled", "(Z)V", C14170v8.h.f104147L, "setSelection", "(I)V", "Landroid/widget/AdapterView$OnItemSelectedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnItemSelectedListener", "(Landroid/widget/AdapterView$OnItemSelectedListener;)V", "Landroid/widget/Spinner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "getSpinner", "()Landroid/widget/Spinner;", "spinner", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "name", "Landroid/widget/ImageView;", "getIndicator", "()Landroid/widget/ImageView;", "indicator", "Landroid/view/View;", "f", "getBackground", "()Landroid/view/View;", C23480G2.f163257g, "getSelectedItemPosition", "()I", "selectedItemPosition", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DropDown extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy spinner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy indicator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy background;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDown(Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        this.spinner = ViewExtensionsKt.m108777J(this, R.id.f117435s);
        this.name = ViewExtensionsKt.m108777J(this, R.id.f117430n);
        this.indicator = ViewExtensionsKt.m108777J(this, R.id.f117436t);
        this.background = ViewExtensionsKt.m108777J(this, R.id.f117419c);
        m108946c();
        m108943d(null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropDown(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(attrs, "attrs");
        this.spinner = ViewExtensionsKt.m108777J(this, R.id.f117435s);
        this.name = ViewExtensionsKt.m108777J(this, R.id.f117430n);
        this.indicator = ViewExtensionsKt.m108777J(this, R.id.f117436t);
        this.background = ViewExtensionsKt.m108777J(this, R.id.f117419c);
        m108946c();
        m108943d(attrs, 0);
    }

    /* JADX INFO: renamed from: d */
    private final void m108943d(AttributeSet attrs, int defStyle) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, com.kursx.smartbook.res.R.styleable.f114273a, defStyle, 0);
            Intrinsics.m151743i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            String string = typedArrayObtainStyledAttributes.getString(com.kursx.smartbook.res.R.styleable.f114275c);
            if (string == null || string.length() == 0) {
                ViewExtensionsKt.m108795p(getName());
            } else {
                getName().setText(string);
            }
            getSpinner().setGravity(typedArrayObtainStyledAttributes.getInt(com.kursx.smartbook.res.R.styleable.f114274b, 3));
            Unit unit = Unit.f175455a;
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attrs, com.kursx.smartbook.res.R.styleable.f114273a, defStyle, 0);
            Intrinsics.m151743i(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            if (typedArrayObtainStyledAttributes2.getBoolean(com.kursx.smartbook.res.R.styleable.f114276d, false)) {
                ViewExtensionsKt.m108795p(getName());
                ViewExtensionsKt.m108795p(getIndicator());
                ViewExtensionsKt.m108795p(getBackground());
                Spinner spinner = getSpinner();
                ViewExtensionsKt.m108770C(spinner, null, null, 0, null, 11, null);
                ViewExtensionsKt.m108768A(spinner, null, 0, null, null, 13, null);
                spinner.setMinimumHeight(-2);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        getIndicator().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DropDown.m108944e(this.f118430b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m108944e(DropDown dropDown, View view) {
        dropDown.getSpinner().performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m108945f(DropDown dropDown, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        dropDown.getSpinner().setOnItemSelectedListener(onItemSelectedListener);
    }

    /* JADX INFO: renamed from: c */
    public final void m108946c() {
        View.inflate(getContext(), R.layout.f117458q, this);
    }

    @Override // android.view.View
    @NotNull
    public final View getBackground() {
        return (View) this.background.getValue();
    }

    @NotNull
    public final ImageView getIndicator() {
        return (ImageView) this.indicator.getValue();
    }

    @NotNull
    public final TextView getName() {
        return (TextView) this.name.getValue();
    }

    public final int getSelectedItemPosition() {
        return getSpinner().getSelectedItemPosition();
    }

    @NotNull
    public final Spinner getSpinner() {
        return (Spinner) this.spinner.getValue();
    }

    @Override // android.view.View
    public void setEnabled(boolean enable) {
        getSpinner().setEnabled(enable);
        getIndicator().setVisibility(enable ? 0 : 8);
    }

    public final void setOnItemSelectedListener(@Nullable final AdapterView.OnItemSelectedListener listener) {
        post(new Runnable() { // from class: com.kursx.smartbook.shared.view.b
            @Override // java.lang.Runnable
            public final void run() {
                DropDown.m108945f(this.f118428b, listener);
            }
        });
    }

    public final void setSelection(int position) {
        getSpinner().setSelection(position);
    }
}
