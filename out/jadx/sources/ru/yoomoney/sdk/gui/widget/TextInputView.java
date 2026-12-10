package ru.yoomoney.sdk.gui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ViewAnimator;
import androidx.annotation.ColorInt;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.textfield.TextInputLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.gui.utils.text.SimpleTextWatcher;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001:\u0002wxB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010&J9\u0010.\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001f0(j\u0002`*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/JC\u0010.\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u0001002\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001f0(j\u0002`*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u00102J-\u0010.\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00162\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001f0(j\u0002`*¢\u0006\u0004\b.\u00104J\u0015\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u000e¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u000e2\b\b\u0001\u0010:\u001a\u00020\u0006¢\u0006\u0004\b;\u00107J\u0015\u0010>\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u001fH\u0016¢\u0006\u0004\bA\u0010BJ;\u0010C\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001f0(j\u0002`*2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bC\u0010/J!\u0010E\u001a\u00020D2\u0006\u0010'\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u000eH\u0002¢\u0006\u0004\bG\u00109J\u0017\u0010H\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bH\u0010IR\u0017\u0010K\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010O\u001a\u00020)8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR.\u0010U\u001a\u0004\u0018\u00010S2\b\u0010T\u001a\u0004\u0018\u00010S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR.\u0010[\u001a\u0004\u0018\u00010S2\b\u0010T\u001a\u0004\u0018\u00010S8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010ZR$\u0010_\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR6\u0010j\u001a$\u0012 \u0012\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001f0(j\u0002`*\u0012\u0004\u0012\u00020\u00060i0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR(\u0010q\u001a\u0004\u0018\u00010S2\b\u0010T\u001a\u0004\u0018\u00010S8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010X\"\u0004\bp\u0010ZR(\u0010t\u001a\u0004\u0018\u00010S2\b\u0010T\u001a\u0004\u0018\u00010S8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010X\"\u0004\bs\u0010ZR\u0016\u0010v\u001a\u0004\u0018\u00010S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010X¨\u0006y"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/TextInputView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Landroid/util/SparseArray;", "container", "dispatchSaveInstanceState", "(Landroid/util/SparseArray;)V", "dispatchRestoreInstanceState", "Landroid/view/View;", "child", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "Landroid/widget/FrameLayout$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/widget/FrameLayout$LayoutParams;", "", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "iconResId", "Lkotlin/Function1;", "Landroidx/appcompat/widget/AppCompatEditText;", "Lru/yoomoney/sdk/gui/widget/ActionShowPredicate;", "predicate", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addAction", "(ILkotlin/jvm/functions/Function1;Landroid/view/View$OnClickListener;)I", "", "contentDescription", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;Landroid/view/View$OnClickListener;)I", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)I", "index", "displayAction", "(I)V", "displayAppropriateAction", "()V", "color", "tintColor", "Landroid/content/res/ColorStateList;", "colorStateList", "tintColorStateList", "(Landroid/content/res/ColorStateList;)V", "enabled", "setEnabled", "(Z)V", "h", "Landroid/widget/ImageView;", "i", "(ILandroid/view/View$OnClickListener;)Landroid/widget/ImageView;", "l", "j", "(Landroid/content/Context;)Landroid/widget/FrameLayout$LayoutParams;", "Lcom/google/android/material/textfield/TextInputLayout;", "inputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "getInputLayout", "()Lcom/google/android/material/textfield/TextInputLayout;", "editText", "Landroidx/appcompat/widget/AppCompatEditText;", "getEditText", "()Landroidx/appcompat/widget/AppCompatEditText;", "", "value", "hint", "Ljava/lang/CharSequence;", "getHint", "()Ljava/lang/CharSequence;", "setHint", "(Ljava/lang/CharSequence;)V", "label", "getLabel", "setLabel", "Landroid/view/View$OnFocusChangeListener;", "inputOnFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "getInputOnFocusChangeListener", "()Landroid/view/View$OnFocusChangeListener;", "setInputOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "Landroid/widget/ViewAnimator;", "animator", "Landroid/widget/ViewAnimator;", "", "Lkotlin/Pair;", "actions", "Ljava/util/List;", "Ljava/lang/Runnable;", "showHint", "Ljava/lang/Runnable;", "getError", "setError", "error", "getText", "setText", "text", "getActualHint", "actualHint", "NonFocusableStubView", "SavedState", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class TextInputView extends FrameLayout {

    @NotNull
    private final List<Pair<Function1<AppCompatEditText, Boolean>, Integer>> actions;

    @NotNull
    private final ViewAnimator animator;

    @NotNull
    private final AppCompatEditText editText;

    @Nullable
    private CharSequence hint;

    @NotNull
    private final TextInputLayout inputLayout;

    @Nullable
    private View.OnFocusChangeListener inputOnFocusChangeListener;

    @Nullable
    private CharSequence label;

    @NotNull
    private final Runnable showHint;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/TextInputView$NonFocusableStubView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onFocusChanged", "", "gainFocus", "", "direction", "previouslyFocusedRect", "Landroid/graphics/Rect;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class NonFocusableStubView extends View {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NonFocusableStubView(Context context, AttributeSet attributeSet, int i3) {
            super(context, attributeSet, i3);
            Intrinsics.m151744j(context, "context");
            setFocusable(false);
        }

        public /* synthetic */ NonFocusableStubView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
        }

        @Override // android.view.View
        protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
            if (gainFocus) {
                setFocusable(false);
            }
            super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0012\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/TextInputView$SavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "superState", "<init>", "(Landroid/os/Parcelable;)V", "Landroid/os/Parcel;", "parcel", "Ljava/lang/ClassLoader;", "classLoader", "(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V", "out", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/util/SparseArray;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/util/SparseArray;", "c", "()Landroid/util/SparseArray;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/util/SparseArray;)V", "childrenStates", "CREATOR", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class SavedState extends View.BaseSavedState {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private SparseArray childrenStates;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widget.TextInputView$SavedState$CREATOR, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/TextInputView$SavedState$CREATOR;", "Landroid/os/Parcelable$ClassLoaderCreator;", "Lru/yoomoney/sdk/gui/widget/TextInputView$SavedState;", "<init>", "()V", "Landroid/os/Parcel;", "source", "Ljava/lang/ClassLoader;", "loader", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Lru/yoomoney/sdk/gui/widget/TextInputView$SavedState;", "a", "(Landroid/os/Parcel;)Lru/yoomoney/sdk/gui/widget/TextInputView$SavedState;", "", "size", "", "c", "(I)[Lru/yoomoney/sdk/gui/widget/TextInputView$SavedState;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Companion implements Parcelable.ClassLoaderCreator<SavedState> {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel source) {
                Intrinsics.m151744j(source, "source");
                return createFromParcel(source, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel source, ClassLoader loader) {
                Intrinsics.m151744j(source, "source");
                return new SavedState(source, loader, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        private SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            this.childrenStates = parcel.readSparseArray(classLoader);
        }

        public /* synthetic */ SavedState(Parcel parcel, ClassLoader classLoader, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel, classLoader);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState) {
            super(superState);
            Intrinsics.m151744j(superState, "superState");
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final SparseArray getChildrenStates() {
            return this.childrenStates;
        }

        /* JADX INFO: renamed from: d */
        public final void m166368d(SparseArray sparseArray) {
            this.childrenStates = sparseArray;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            Intrinsics.m151744j(out, "out");
            super.writeToParcel(out, flags);
            SparseArray sparseArray = this.childrenStates;
            Intrinsics.m151742h(sparseArray, "null cannot be cast to non-null type android.util.SparseArray<kotlin.Any>");
            out.writeSparseArray(sparseArray);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widget.TextInputView$setEnabled$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    /* synthetic */ class C269441 extends FunctionReferenceImpl implements Function1<Integer, View> {
        C269441(Object obj) {
            super(1, obj, ViewAnimator.class, "getChildAt", "getChildAt(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: M */
        public final View m166372M(int i3) {
            return ((ViewAnimator) this.receiver).getChildAt(i3);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m166372M(((Number) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInputView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.actions = new ArrayList();
        if (isInEditMode()) {
            AppCompatEditText appCompatEditText = new AppCompatEditText(context);
            this.editText = appCompatEditText;
            TextInputLayout textInputLayout = new TextInputLayout(context);
            textInputLayout.addView(appCompatEditText);
            this.inputLayout = textInputLayout;
            addView(textInputLayout, generateDefaultLayoutParams());
            ViewAnimator viewAnimator = new ViewAnimator(context);
            this.animator = viewAnimator;
            addView(viewAnimator, m166363j(context));
        } else {
            View.inflate(context, R.layout.f189937j, this);
            View viewFindViewById = findViewById(R.id.f189865G);
            Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.input_layout)");
            this.inputLayout = (TextInputLayout) viewFindViewById;
            View viewFindViewById2 = findViewById(R.id.f189926y);
            Intrinsics.m151743i(viewFindViewById2, "findViewById(R.id.edit_text)");
            this.editText = (AppCompatEditText) viewFindViewById2;
            View viewFindViewById3 = findViewById(R.id.f189891d);
            ViewAnimator viewAnimator2 = (ViewAnimator) viewFindViewById3;
            NonFocusableStubView nonFocusableStubView = new NonFocusableStubView(context, null, 0, 6, null);
            nonFocusableStubView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            viewAnimator2.addView(nonFocusableStubView);
            Intrinsics.m151743i(viewFindViewById3, "findViewById<ViewAnimato…         })\n            }");
            this.animator = viewAnimator2;
        }
        m166361h(R.drawable.f189848g, new Function1<AppCompatEditText, Boolean>() { // from class: ru.yoomoney.sdk.gui.widget.TextInputView.3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AppCompatEditText it) {
                Editable text;
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it.isEnabled() && it.hasFocus() && (text = it.getText()) != null && text.length() != 0);
            }
        }, new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widget.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextInputView.m166358e(this.f190442b, view);
            }
        });
        this.showHint = new Runnable() { // from class: ru.yoomoney.sdk.gui.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                TextInputView.m166359f(this.f190443b);
            }
        };
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ru.yoomoney.sdk.gui.widget.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                TextInputView.m166360g(this.f190444a, view, z2);
            }
        });
        this.editText.addTextChangedListener(new SimpleTextWatcher() { // from class: ru.yoomoney.sdk.gui.widget.TextInputView.7
            @Override // ru.yoomoney.sdk.gui.utils.text.SimpleTextWatcher, android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Intrinsics.m151744j(s2, "s");
                TextInputView.this.displayAppropriateAction();
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190183t1, i3, 0);
        setText(typedArrayObtainStyledAttributes.getString(R.styleable.f189976C1));
        setError(typedArrayObtainStyledAttributes.getString(R.styleable.f190203x1));
        setHint(typedArrayObtainStyledAttributes.getString(R.styleable.f190208y1));
        setLabel(typedArrayObtainStyledAttributes.getString(R.styleable.f189966A1));
        AppCompatEditText appCompatEditText2 = this.editText;
        appCompatEditText2.setInputType(typedArrayObtainStyledAttributes.getInt(R.styleable.f190198w1, 1));
        appCompatEditText2.setMaxLines(typedArrayObtainStyledAttributes.getInt(R.styleable.f190193v1, Integer.MAX_VALUE));
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.f189971B1, Integer.MAX_VALUE);
        InputFilter[] filters = appCompatEditText2.getFilters();
        Intrinsics.m151743i(filters, "filters");
        appCompatEditText2.setFilters((InputFilter[]) ArraysKt.m150855J(filters, new InputFilter.LengthFilter(integer)));
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f190188u1, 0);
        if (dimensionPixelSize > 0.0f) {
            appCompatEditText2.setTextSize(0, dimensionPixelSize);
        }
        appCompatEditText2.setHintTextColor(ContextCompat.getColor(context, R.color.f189816h));
        this.inputLayout.setHintEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f190213z1, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ int addAction$default(TextInputView textInputView, int i3, String str, Function1 function1, View.OnClickListener onClickListener, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAction");
        }
        if ((i4 & 8) != 0) {
            onClickListener = null;
        }
        return textInputView.addAction(i3, str, function1, onClickListener);
    }

    public static /* synthetic */ int addAction$default(TextInputView textInputView, int i3, Function1 function1, View.OnClickListener onClickListener, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAction");
        }
        if ((i4 & 4) != 0) {
            onClickListener = null;
        }
        return textInputView.addAction(i3, function1, onClickListener);
    }

    static /* synthetic */ int addCloseAction$default(TextInputView textInputView, int i3, Function1 function1, View.OnClickListener onClickListener, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCloseAction");
        }
        if ((i4 & 4) != 0) {
            onClickListener = null;
        }
        return textInputView.m166361h(i3, function1, onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m166358e(TextInputView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Editable text = this$0.editText.getText();
        if (text != null) {
            text.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m166359f(TextInputView this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.editText.setHint(this$0.hint);
        this$0.inputLayout.setHint(this$0.getActualHint());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m166360g(TextInputView this$0, View view, boolean z2) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m166365l();
        this$0.displayAppropriateAction();
        View.OnFocusChangeListener onFocusChangeListener = this$0.inputOnFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z2);
        }
    }

    private final CharSequence getActualHint() {
        CharSequence charSequence = this.label;
        return charSequence == null ? this.hint : charSequence;
    }

    /* JADX INFO: renamed from: h */
    private final int m166361h(int iconResId, Function1 predicate, View.OnClickListener listener) {
        ImageView imageViewM166362i = m166362i(iconResId, listener);
        imageViewM166362i.setContentDescription(getContext().getString(R.string.f189955e));
        return addAction(imageViewM166362i, predicate);
    }

    /* JADX INFO: renamed from: i */
    private final ImageView m166362i(int iconResId, View.OnClickListener listener) {
        Drawable drawableM166259a;
        ImageView imageView = new ImageView(getContext());
        imageView.setBackgroundResource(R.drawable.f189846e);
        Context context = imageView.getContext();
        Intrinsics.m151743i(context, "context");
        int iM166265e = GuiContextExtensions.m166265e(context, R.attr.f189788f);
        Drawable drawableM875b = AppCompatResources.m875b(imageView.getContext(), iconResId);
        if (drawableM875b != null) {
            Intrinsics.m151743i(drawableM875b, "getDrawable(context, iconResId)");
            drawableM166259a = DrawableExtensions.m166259a(drawableM875b, iM166265e);
        } else {
            drawableM166259a = null;
        }
        imageView.setImageDrawable(drawableM166259a);
        imageView.setOnClickListener(listener);
        return imageView;
    }

    /* JADX INFO: renamed from: j */
    private final FrameLayout.LayoutParams m166363j(Context context) {
        FrameLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.gravity = 8388613;
        int iM166262b = GuiContextExtensions.m166262b(context, 24);
        layoutParamsGenerateDefaultLayoutParams.width = iM166262b;
        layoutParamsGenerateDefaultLayoutParams.height = iM166262b;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m166364k(TextInputView this$0, ColorStateList colorStateList) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(colorStateList, "$colorStateList");
        ViewCompat.m27863B0(this$0.editText, colorStateList);
        int childCount = this$0.animator.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = this$0.animator.getChildAt(i3);
            ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
            if (imageView != null) {
                ImageViewCompat.m28682c(imageView, colorStateList);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m166365l() {
        this.editText.removeCallbacks(this.showHint);
        CharSequence charSequence = this.label;
        if (charSequence == null || StringsKt.m158041n0(charSequence)) {
            this.editText.setHint(this.hint);
        } else if (this.editText.hasFocus()) {
            this.editText.postDelayed(this.showHint, 150L);
        } else {
            this.editText.setHint((CharSequence) null);
            this.inputLayout.setHint(getActualHint());
        }
    }

    public final int addAction(int iconResId, @Nullable String contentDescription, @NotNull Function1<? super AppCompatEditText, Boolean> predicate, @Nullable View.OnClickListener listener) {
        Intrinsics.m151744j(predicate, "predicate");
        ImageView imageViewM166362i = m166362i(iconResId, listener);
        imageViewM166362i.setContentDescription(contentDescription);
        return addAction(imageViewM166362i, predicate);
    }

    public final int addAction(int iconResId, @NotNull Function1<? super AppCompatEditText, Boolean> predicate, @Nullable View.OnClickListener listener) {
        Intrinsics.m151744j(predicate, "predicate");
        return addAction(m166362i(iconResId, listener), predicate);
    }

    public final int addAction(@NotNull View view, @NotNull Function1<? super AppCompatEditText, Boolean> predicate) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(predicate, "predicate");
        int childCount = this.animator.getChildCount();
        this.actions.add(new Pair<>(predicate, Integer.valueOf(childCount)));
        this.animator.addView(view);
        return childCount;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(@Nullable View child, @Nullable ViewGroup.LayoutParams params) {
        super.addView(child, params);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(@NotNull SparseArray<Parcelable> container) {
        Intrinsics.m151744j(container, "container");
        dispatchThawSelfOnly(container);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(@NotNull SparseArray<Parcelable> container) {
        Intrinsics.m151744j(container, "container");
        dispatchFreezeSelfOnly(container);
    }

    public final void displayAction(int index) {
        this.animator.setDisplayedChild(index);
    }

    public final void displayAppropriateAction() {
        Pair<Function1<AppCompatEditText, Boolean>, Integer> pairPrevious;
        List<Pair<Function1<AppCompatEditText, Boolean>, Integer>> list = this.actions;
        ListIterator<Pair<Function1<AppCompatEditText, Boolean>, Integer>> listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                pairPrevious = null;
                break;
            }
            pairPrevious = listIterator.previous();
        } while (!((Boolean) ((Function1) pairPrevious.getFirst()).invoke(this.editText)).booleanValue());
        Pair<Function1<AppCompatEditText, Boolean>, Integer> pair = pairPrevious;
        int iIntValue = pair != null ? ((Number) pair.m150682f()).intValue() : 0;
        if (this.animator.getDisplayedChild() != iIntValue) {
            this.animator.setDisplayedChild(iIntValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    @NotNull
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        FrameLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = super.generateDefaultLayoutParams();
        Intrinsics.m151743i(layoutParamsGenerateDefaultLayoutParams, "super.generateDefaultLayoutParams()");
        return layoutParamsGenerateDefaultLayoutParams;
    }

    @NotNull
    public final AppCompatEditText getEditText() {
        return this.editText;
    }

    @Nullable
    public final CharSequence getError() {
        return this.inputLayout.getError();
    }

    @Nullable
    public final CharSequence getHint() {
        return this.hint;
    }

    @NotNull
    public final TextInputLayout getInputLayout() {
        return this.inputLayout;
    }

    @Nullable
    public final View.OnFocusChangeListener getInputOnFocusChangeListener() {
        return this.inputOnFocusChangeListener;
    }

    @Nullable
    public final CharSequence getLabel() {
        return this.label;
    }

    @Nullable
    public final CharSequence getText() {
        return this.editText.getText();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed) {
            ViewGroup.LayoutParams layoutParams = this.animator.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            ViewParent parent = this.editText.getParent();
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            ViewGroup.LayoutParams layoutParams3 = frameLayout != null ? frameLayout.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i3 = marginLayoutParams != null ? marginLayoutParams.topMargin : 0;
            AppCompatEditText appCompatEditText = this.editText;
            layoutParams2.topMargin = ((i3 + (this.editText.getPaddingTop() / 2)) + appCompatEditText.getLineBounds(appCompatEditText.getLineCount() - 1, null)) - layoutParams2.height;
            this.animator.setLayoutParams(layoutParams2);
            if (this.editText.isEnabled()) {
                AppCompatEditText appCompatEditText2 = this.editText;
                appCompatEditText2.setPadding(appCompatEditText2.getPaddingLeft(), this.editText.getPaddingTop(), layoutParams2.leftMargin + layoutParams2.width + layoutParams2.rightMargin, this.editText.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(@NotNull Parcelable state) {
        Intrinsics.m151744j(state, "state");
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).restoreHierarchyState(savedState.getChildrenStates());
        }
    }

    @Override // android.view.View
    @Nullable
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        SavedState savedState = parcelableOnSaveInstanceState != null ? new SavedState(parcelableOnSaveInstanceState) : null;
        if (savedState != null) {
            savedState.m166368d(new SparseArray());
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).saveHierarchyState(savedState != null ? savedState.getChildrenStates() : null);
        }
        return savedState;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.editText.setEnabled(enabled);
        for (View view : SequencesKt.m157796D(CollectionsKt.m151120g0(RangesKt.m151920u(0, this.animator.getChildCount())), new C269441(this.animator))) {
            if (view != null) {
                view.setEnabled(enabled);
            }
        }
        this.animator.animate().setDuration(255L).alpha(enabled ? 1.0f : 0.0f);
    }

    public final void setError(@Nullable CharSequence charSequence) {
        this.inputLayout.setError(charSequence);
        m166365l();
    }

    public final void setHint(@Nullable CharSequence charSequence) {
        this.hint = charSequence;
        m166365l();
    }

    public final void setInputOnFocusChangeListener(@Nullable View.OnFocusChangeListener onFocusChangeListener) {
        this.inputOnFocusChangeListener = onFocusChangeListener;
    }

    public final void setLabel(@Nullable CharSequence charSequence) {
        this.label = charSequence;
        m166365l();
    }

    public final void setText(@Nullable CharSequence charSequence) {
        this.editText.setText(charSequence);
    }

    public final void tintColor(@ColorInt int color) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
        Intrinsics.m151743i(colorStateListValueOf, "valueOf(color)");
        tintColorStateList(colorStateListValueOf);
    }

    public final void tintColorStateList(@NotNull final ColorStateList colorStateList) {
        Intrinsics.m151744j(colorStateList, "colorStateList");
        postOnAnimation(new Runnable() { // from class: ru.yoomoney.sdk.gui.widget.c
            @Override // java.lang.Runnable
            public final void run() {
                TextInputView.m166364k(this.f190437b, colorStateList);
            }
        });
    }
}
