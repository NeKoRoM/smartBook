package ru.yoomoney.sdk.gui.widget.pager;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001aB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u001d\u001a\u00020\u0007H\u0007¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00132\u0006\u0010,\u001a\u00020/2\b\b\u0002\u0010\u001d\u001a\u00020\u0007H\u0007¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020\u00132\u0006\u00103\u001a\u0002022\b\b\u0002\u0010\u001d\u001a\u00020\u0007H\u0007¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u001fJ\u0017\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0007H\u0016¢\u0006\u0004\b<\u0010\u001fJ\u001f\u0010?\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0007H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00132\u0006\u0010;\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010GR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010GR\u0014\u0010J\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010GR\u0014\u0010L\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010KR\u0016\u0010M\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010KR\u0016\u0010N\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010KR\u0016\u0010P\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010OR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010KR\u0016\u0010R\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010OR\u0016\u0010S\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010KR\u0016\u0010V\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010OR\u0016\u0010X\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010OR\u0016\u0010Z\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0016\u0010\\\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010UR\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006b"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator;", "Landroid/view/View;", "Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "count", "", "longOffset", "shortOffset", "threeRadius", "pageFillRadius", "", "h", "(Landroid/graphics/Canvas;IFFFF)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/MotionEvent;)V", "e", "g", "f", "initialPosition", "i", "(I)V", "item", "setCurrentItem", "measureSpec", "j", "(I)I", CampaignEx.JSON_KEY_AD_K, "onDraw", "(Landroid/graphics/Canvas;)V", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/viewpager/widget/ViewPager;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, C13832nb.f102296q, "(Landroidx/viewpager/widget/ViewPager;I)V", "Landroidx/viewpager2/widget/ViewPager2;", "o", "(Landroidx/viewpager2/widget/ViewPager2;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "l", "(Landroidx/recyclerview/widget/RecyclerView;I)V", C14170v8.h.f104147L, "positionOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IF)V", "a", "state", "c", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/os/Parcelable;", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "onSaveInstanceState", "()Landroid/os/Parcelable;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paintPageFill", "paintStroke", "paintFill", "I", "touchSlop", "currentPage", "snapPage", "F", "pageOffset", "scrollState", "lastMotionX", "activePointerId", "m", "Z", "isDragging", "radius", "gapSize", TtmlNode.TAG_P, "isCentered", CampaignEx.JSON_KEY_AD_Q, "isSnap", "Lru/yoomoney/sdk/gui/widget/pager/AttacherPagerIndicator;", "r", "Lru/yoomoney/sdk/gui/widget/pager/AttacherPagerIndicator;", "attacherPagerIndicator", "SavedState", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class CirclePageIndicator extends View implements ScrollListener {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Paint paintPageFill;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Paint paintStroke;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Paint paintFill;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int touchSlop;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int currentPage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int snapPage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float pageOffset;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int scrollState;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float lastMotionX;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int activePointerId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isDragging;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float radius;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float gapSize;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isCentered;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean isSnap;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private AttacherPagerIndicator attacherPagerIndicator;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0012\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator$SavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "superState", "<init>", "(Landroid/os/Parcelable;)V", "Landroid/os/Parcel;", ScarConstants.IN_SIGNAL_KEY, "(Landroid/os/Parcel;)V", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "currentPage", "CREATOR", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class SavedState extends View.BaseSavedState {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int currentPage;

        /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widget.pager.CirclePageIndicator$SavedState$CREATOR, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator$SavedState$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator$SavedState;", "<init>", "()V", "Landroid/os/Parcel;", ScarConstants.IN_SIGNAL_KEY, "a", "(Landroid/os/Parcel;)Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator$SavedState;", "", "size", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)[Lru/yoomoney/sdk/gui/widget/pager/CirclePageIndicator$SavedState;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Companion implements Parcelable.Creator<SavedState> {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel in) {
                Intrinsics.m151744j(in, "in");
                return new SavedState(in, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.currentPage = parcel.readInt();
        }

        public /* synthetic */ SavedState(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState) {
            super(superState);
            Intrinsics.m151744j(superState, "superState");
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getCurrentPage() {
            return this.currentPage;
        }

        /* JADX INFO: renamed from: d */
        public final void m166494d(int i3) {
            this.currentPage = i3;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            Intrinsics.m151744j(dest, "dest");
            super.writeToParcel(dest, flags);
            dest.writeInt(this.currentPage);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CirclePageIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CirclePageIndicator(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        Paint paint = new Paint(1);
        this.paintPageFill = paint;
        Paint paint2 = new Paint(1);
        this.paintStroke = paint2;
        Paint paint3 = new Paint(1);
        this.paintFill = paint3;
        this.lastMotionX = -1.0f;
        this.activePointerId = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190135j3, i3, 0);
        Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…geIndicator, defStyle, 0)");
        this.isCentered = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f190145l3, false);
        Paint.Style style = Paint.Style.FILL;
        paint3.setStyle(style);
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.f190150m3, 0));
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(style);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.f190160o3, 0));
        this.radius = typedArrayObtainStyledAttributes.getDimension(R.styleable.f190165p3, 0.0f);
        this.isSnap = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f190170q3, true);
        this.gapSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.f190155n3, 0.0f);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.f190140k3);
        if (drawable != null) {
            setBackground(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.touchSlop = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    public /* synthetic */ CirclePageIndicator(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? R.attr.f189808z : i3);
    }

    /* JADX INFO: renamed from: d */
    private final void m166476d(MotionEvent event) {
        this.activePointerId = event.getPointerId(0);
        this.lastMotionX = event.getX();
    }

    /* JADX INFO: renamed from: e */
    private final void m166477e(MotionEvent event) {
        float x2 = event.getX(event.findPointerIndex(this.activePointerId)) - this.lastMotionX;
        if (this.isDragging || Math.abs(x2) <= this.touchSlop) {
            return;
        }
        this.isDragging = true;
    }

    /* JADX INFO: renamed from: f */
    private final void m166478f(MotionEvent event) {
        int actionIndex = event.getActionIndex();
        this.lastMotionX = event.getX(actionIndex);
        this.activePointerId = event.getPointerId(actionIndex);
    }

    /* JADX INFO: renamed from: g */
    private final void m166479g(MotionEvent event) {
        int actionIndex = event.getActionIndex();
        if (event.getPointerId(actionIndex) == this.activePointerId) {
            this.activePointerId = event.getPointerId(actionIndex == 0 ? 1 : 0);
        }
        this.lastMotionX = event.getX(event.findPointerIndex(this.activePointerId));
    }

    /* JADX INFO: renamed from: h */
    private final void m166480h(Canvas canvas, int count, float longOffset, float shortOffset, float threeRadius, float pageFillRadius) {
        for (int i3 = 0; i3 < count; i3++) {
            float f3 = (i3 * threeRadius) + longOffset;
            if (this.paintPageFill.getAlpha() > 0) {
                canvas.drawCircle(f3, shortOffset, pageFillRadius, this.paintPageFill);
            }
            float f4 = this.radius;
            if (pageFillRadius != f4) {
                canvas.drawCircle(f3, shortOffset, f4, this.paintStroke);
            }
        }
        boolean z2 = this.isSnap;
        float f5 = (z2 ? this.snapPage : this.currentPage) * threeRadius;
        if (!z2) {
            f5 += this.pageOffset * threeRadius;
        }
        canvas.drawCircle(longOffset + f5, shortOffset, this.radius, this.paintFill);
    }

    /* JADX INFO: renamed from: i */
    private final void m166481i(int initialPosition) {
        AttacherPagerIndicator attacherPagerIndicator = this.attacherPagerIndicator;
        if (attacherPagerIndicator != null) {
            attacherPagerIndicator.mo166475b(this);
        }
        invalidate();
        setCurrentItem(initialPosition);
    }

    /* JADX INFO: renamed from: j */
    private final int m166482j(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            return size;
        }
        AttacherPagerIndicator attacherPagerIndicator = this.attacherPagerIndicator;
        int count = attacherPagerIndicator != null ? attacherPagerIndicator.getCount() : 0;
        float paddingLeft = getPaddingLeft() + getPaddingRight();
        float f3 = this.radius;
        int i3 = (int) (paddingLeft + (count * 2.0f * f3) + ((count - 1) * f3) + 1.0f);
        return mode == Integer.MIN_VALUE ? RangesKt.m151907h(i3, size) : i3;
    }

    /* JADX INFO: renamed from: k */
    private final int m166483k(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.radius * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? RangesKt.m151907h(paddingTop, size) : paddingTop;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m166484m(CirclePageIndicator circlePageIndicator, RecyclerView recyclerView, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setRecyclerView");
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        circlePageIndicator.m166490l(recyclerView, i3);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m166485p(CirclePageIndicator circlePageIndicator, ViewPager viewPager, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setViewPager");
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        circlePageIndicator.m166491n(viewPager, i3);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m166486q(CirclePageIndicator circlePageIndicator, ViewPager2 viewPager2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setViewPager");
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        circlePageIndicator.m166492o(viewPager2, i3);
    }

    private final void setCurrentItem(int item) {
        AttacherPagerIndicator attacherPagerIndicator = this.attacherPagerIndicator;
        if (attacherPagerIndicator != null) {
            attacherPagerIndicator.mo166474a(item);
        }
        this.currentPage = item;
        invalidate();
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.ScrollListener
    /* JADX INFO: renamed from: a */
    public void mo166487a(int position) {
        if (this.isSnap || this.scrollState == 0) {
            this.currentPage = position;
            this.snapPage = position;
            invalidate();
        }
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.ScrollListener
    /* JADX INFO: renamed from: b */
    public void mo166488b(int position, float positionOffset) {
        this.currentPage = position;
        this.pageOffset = positionOffset;
        invalidate();
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.ScrollListener
    /* JADX INFO: renamed from: c */
    public void mo166489c(int state) {
        this.scrollState = state;
    }

    /* JADX INFO: renamed from: l */
    public final void m166490l(RecyclerView recyclerView, int initialPosition) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        if (recyclerView.getAdapter() == null) {
            throw new IllegalArgumentException("RecyclerView does not have adapter instance.");
        }
        boolean z2 = recyclerView.getLayoutManager() instanceof LinearLayoutManager;
        this.attacherPagerIndicator = new RecyclerViewAttacherPagerIndicator(recyclerView);
        m166481i(initialPosition);
    }

    /* JADX INFO: renamed from: n */
    public final void m166491n(ViewPager view, int initialPosition) {
        Intrinsics.m151744j(view, "view");
        if (view.getAdapter() == null) {
            throw new IllegalArgumentException("ViewPager does not have adapter instance.");
        }
        this.attacherPagerIndicator = new ViewPagerAttacherPagerIndicator(view);
        m166481i(initialPosition);
    }

    /* JADX INFO: renamed from: o */
    public final void m166492o(ViewPager2 view, int initialPosition) {
        Intrinsics.m151744j(view, "view");
        if (view.getAdapter() == null) {
            throw new IllegalArgumentException("ViewPager2 does not have adapter instance.");
        }
        this.attacherPagerIndicator = new ViewPager2AttacherPagerIndicator(view);
        m166481i(initialPosition);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        AttacherPagerIndicator attacherPagerIndicator = this.attacherPagerIndicator;
        int count = attacherPagerIndicator != null ? attacherPagerIndicator.getCount() : 0;
        if (count == 0) {
            return;
        }
        if (this.currentPage >= count) {
            setCurrentItem(count - 1);
            return;
        }
        float f3 = (this.radius * 3.0f) + this.gapSize;
        float paddingTop = getPaddingTop() + this.radius;
        float paddingLeft = getPaddingLeft();
        float f4 = this.radius;
        float width = paddingLeft + f4;
        if (this.isCentered) {
            width += (((getWidth() - getPaddingLeft()) - getPaddingRight()) - (((count * f3) - f4) - this.gapSize)) / 2.0f;
        }
        float strokeWidth = this.radius;
        if (this.paintStroke.getStrokeWidth() > 0.0f) {
            strokeWidth -= this.paintStroke.getStrokeWidth() / 2.0f;
        }
        m166480h(canvas, count, width, paddingTop, f3, strokeWidth);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(m166482j(widthMeasureSpec), m166483k(heightMeasureSpec));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        Intrinsics.m151744j(state, "state");
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.currentPage = savedState.getCurrentPage();
        this.snapPage = savedState.getCurrentPage();
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            return null;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.m166494d(this.currentPage);
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0042  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        AttacherPagerIndicator attacherPagerIndicator;
        AttacherPagerIndicator attacherPagerIndicator2;
        Intrinsics.m151744j(event, "event");
        if (super.onTouchEvent(event)) {
            return true;
        }
        AttacherPagerIndicator attacherPagerIndicator3 = this.attacherPagerIndicator;
        int count = attacherPagerIndicator3 != null ? attacherPagerIndicator3.getCount() : 0;
        if (count == 0) {
            return false;
        }
        int action = event.getAction() & 255;
        if (action == 0) {
            m166476d(event);
        } else if (action == 1) {
            if (!this.isDragging) {
                float width = getWidth() / 2.0f;
                float width2 = getWidth() / 6.0f;
                if (this.currentPage <= 0 && event.getX() < width - width2) {
                    if (action != 3 && (attacherPagerIndicator2 = this.attacherPagerIndicator) != null) {
                        attacherPagerIndicator2.mo166474a(this.currentPage - 1);
                    }
                    return true;
                }
                if (this.currentPage < count - 1 && event.getX() > width + width2 && action != 3 && (attacherPagerIndicator = this.attacherPagerIndicator) != null) {
                    attacherPagerIndicator.mo166474a(this.currentPage + 1);
                }
                return true;
            }
        } else if (action == 2) {
            m166477e(event);
        } else if (action != 3) {
            if (action == 5) {
                m166478f(event);
            } else if (action == 6) {
                m166479g(event);
            }
        } else if (!this.isDragging) {
            float width3 = getWidth() / 2.0f;
            float width4 = getWidth() / 6.0f;
            if (this.currentPage <= 0) {
            }
            if (this.currentPage < count - 1) {
                attacherPagerIndicator.mo166474a(this.currentPage + 1);
                return true;
            }
        }
        return true;
    }

    @JvmOverloads
    public final void setRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        m166484m(this, recyclerView, 0, 2, null);
    }

    @JvmOverloads
    public final void setViewPager(@NotNull ViewPager view) {
        Intrinsics.m151744j(view, "view");
        m166485p(this, view, 0, 2, null);
    }

    @JvmOverloads
    public final void setViewPager(@NotNull ViewPager2 view) {
        Intrinsics.m151744j(view, "view");
        m166486q(this, view, 0, 2, null);
    }
}
