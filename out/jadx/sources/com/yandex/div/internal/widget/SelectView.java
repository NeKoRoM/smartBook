package com.yandex.div.internal.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR0\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, m150671d2 = {"Lcom/yandex/div/internal/widget/SelectView;", "Lcom/yandex/div/internal/widget/EllipsizedTextView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "", "items", "", "setItems", "(Ljava/util/List;)V", "", "changed", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "onDetachedFromWindow", "()V", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "Lkotlin/Function1;", "x", "Lkotlin/jvm/functions/Function1;", "getOnItemSelectedListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemSelectedListener", "(Lkotlin/jvm/functions/Function1;)V", "onItemSelectedListener", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "y", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "getFocusTracker", "()Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "setFocusTracker", "(Lcom/yandex/div/core/view2/reuse/InputFocusTracker;)V", "focusTracker", "Lcom/yandex/div/internal/widget/SelectView$PopupWindow;", "z", "Lcom/yandex/div/internal/widget/SelectView$PopupWindow;", "popupWindow", "PopupWindow", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class SelectView extends EllipsizedTextView {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Function1 onItemSelectedListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private InputFocusTracker focusTracker;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final PopupWindow popupWindow;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0015\u001a\u00060\u0010R\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/internal/widget/SelectView$PopupWindow;", "Landroidx/appcompat/widget/ListPopupWindow;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", C13467f5.f100134u, "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "L", "Landroid/content/Context;", "Lcom/yandex/div/internal/widget/SelectView$PopupWindow$PopupAdapter;", "M", "Lcom/yandex/div/internal/widget/SelectView$PopupWindow$PopupAdapter;", "S", "()Lcom/yandex/div/internal/widget/SelectView$PopupWindow$PopupAdapter;", "adapter", "PopupAdapter", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static class PopupWindow extends ListPopupWindow {

        /* JADX INFO: renamed from: L, reason: from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: M, reason: from kotlin metadata */
        private final PopupAdapter adapter;

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/internal/widget/SelectView$PopupWindow$PopupAdapter;", "Landroid/widget/BaseAdapter;", "<init>", "(Lcom/yandex/div/internal/widget/SelectView$PopupWindow;)V", "Landroid/widget/TextView;", "a", "()Landroid/widget/TextView;", "", "", "newItems", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;)V", "", "getCount", "()I", C14170v8.h.f104147L, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/String;", "", "getItemId", "(I)J", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "c", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/widget/TextView;", "Ljava/util/List;", "items", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        @SourceDebugExtension
        public final class PopupAdapter extends BaseAdapter {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private List items = CollectionsKt.m151042n();

            public PopupAdapter() {
            }

            /* JADX INFO: renamed from: a */
            private final TextView m123757a() {
                TextView textView = new TextView(PopupWindow.this.context, null, R.attr.spinnerDropDownItemStyle);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setSingleLine(true);
                DisplayMetrics displayMetrics = textView.getResources().getDisplayMetrics();
                Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
                textView.setLayoutParams(new ViewGroup.LayoutParams(-1, BaseDivViewExtensionsKt.m121327I(48, displayMetrics)));
                textView.setTextAlignment(5);
                return textView;
            }

            @Override // android.widget.Adapter
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String getItem(int position) {
                return (String) this.items.get(position);
            }

            @Override // android.widget.Adapter
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public TextView getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = m123757a();
                }
                Intrinsics.m151742h(convertView, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) convertView;
                textView.setText(getItem(position));
                return textView;
            }

            /* JADX INFO: renamed from: d */
            public final void m123760d(List newItems) {
                Intrinsics.m151744j(newItems, "newItems");
                this.items = newItems;
                notifyDataSetChanged();
            }

            @Override // android.widget.Adapter
            public int getCount() {
                return this.items.size();
            }

            @Override // android.widget.Adapter
            public long getItemId(int position) {
                return position;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PopupWindow(Context context, AttributeSet attributeSet, int i3) {
            super(context, attributeSet, i3);
            Intrinsics.m151744j(context, "context");
            this.context = context;
            this.adapter = new PopupAdapter();
        }

        public /* synthetic */ PopupWindow(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? androidx.appcompat.R.attr.f1662H : i3);
        }

        /* JADX INFO: renamed from: S, reason: from getter */
        public PopupAdapter getAdapter() {
            return this.adapter;
        }

        /* JADX INFO: renamed from: T */
        public void m123756T() {
            ListView listViewMo1052j = mo1052j();
            if (listViewMo1052j != null) {
                listViewMo1052j.setSelectionAfterHeaderView();
            }
        }

        @Override // androidx.appcompat.widget.ListPopupWindow, androidx.appcompat.view.menu.ShowableListMenu
        public void show() {
            if (mo1052j() == null) {
                super.show();
                ListView listViewMo1052j = mo1052j();
                if (listViewMo1052j != null) {
                    listViewMo1052j.setChoiceMode(1);
                }
            }
            super.show();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectView(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
        setOnClickListener(new View.OnClickListener() { // from class: com.yandex.div.internal.widget.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectView.m123752M(this.f135944b, view);
            }
        });
        final PopupWindow popupWindow = new PopupWindow(context, null, 0, 6, null);
        popupWindow.m1636I(true);
        popupWindow.m1630C(this);
        popupWindow.m1638K(new AdapterView.OnItemClickListener() { // from class: com.yandex.div.internal.widget.f
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
                SelectView.m123753N(this.f135945b, popupWindow, adapterView, view, i3, j3);
            }
        });
        popupWindow.m1640M(true);
        popupWindow.m1645c(new ColorDrawable(-1));
        popupWindow.mo1446o(popupWindow.getAdapter());
        this.popupWindow = popupWindow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final void m123752M(SelectView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        InputFocusTracker inputFocusTracker = this$0.focusTracker;
        if (inputFocusTracker != null) {
            BaseDivViewExtensionsKt.m121319E(this$0, inputFocusTracker);
        }
        this$0.popupWindow.m123756T();
        this$0.popupWindow.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final void m123753N(SelectView this$0, PopupWindow this_apply, AdapterView adapterView, View view, int i3, long j3) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(this_apply, "$this_apply");
        this$0.sendAccessibilityEvent(4);
        Function1 function1 = this$0.onItemSelectedListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i3));
        }
        this_apply.dismiss();
    }

    @Nullable
    public final InputFocusTracker getFocusTracker() {
        return this.focusTracker;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnItemSelectedListener() {
        return this.onItemSelectedListener;
    }

    @Override // com.yandex.div.internal.widget.EllipsizedTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.popupWindow.mo1050a()) {
            this.popupWindow.dismiss();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        Intrinsics.m151744j(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setCanOpenPopup(true);
        info.setText(getText());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (changed && this.popupWindow.mo1050a()) {
            this.popupWindow.show();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.m151744j(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0 || !this.popupWindow.mo1050a()) {
            return;
        }
        this.popupWindow.dismiss();
    }

    public final void setFocusTracker(@Nullable InputFocusTracker inputFocusTracker) {
        this.focusTracker = inputFocusTracker;
    }

    public final void setItems(@NotNull List<String> items) {
        Intrinsics.m151744j(items, "items");
        this.popupWindow.getAdapter().m123760d(items);
    }

    public final void setOnItemSelectedListener(@Nullable Function1<? super Integer, Unit> function1) {
        this.onItemSelectedListener = function1;
    }
}
