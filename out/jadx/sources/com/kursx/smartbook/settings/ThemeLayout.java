package com.kursx.smartbook.settings;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001d\u001e\u001fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/settings/ThemeLayout;", "Landroid/view/View$OnClickListener;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Landroid/view/View;Lcom/kursx/smartbook/shared/preferences/Colors;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "c", "a", "v", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;)V", "onClick", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/settings/ThemeLayout$Item;", "Lcom/kursx/smartbook/settings/ThemeLayout$Item;", "day", "f", "night", "g", "auto", "h", "Item", "Companion", "Mode", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ThemeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final int f115517i = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Item day;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Item night;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Item auto;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/ThemeLayout$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/settings/ThemeLayout$Mode;", "a", "(Lcom/kursx/smartbook/prefs/Preferences;)Lcom/kursx/smartbook/settings/ThemeLayout$Mode;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/prefs/Preferences;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f115523a;

            static {
                int[] iArr = new int[Mode.values().length];
                try {
                    iArr[Mode.Day.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Mode.Night.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Mode.Auto.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f115523a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Mode m106761a(Preferences prefs) {
            Intrinsics.m151744j(prefs, "prefs");
            return Mode.valueOf(prefs.m104947h(SBKey.SETTINGS_THEME.f112704c, "Day"));
        }

        /* JADX INFO: renamed from: b */
        public final void m106762b(Preferences prefs) {
            Intrinsics.m151744j(prefs, "prefs");
            int i3 = WhenMappings.f115523a[m106761a(prefs).ordinal()];
            if (i3 == 1) {
                AppCompatDelegate.m603V(1);
            } else if (i3 == 2) {
                AppCompatDelegate.m603V(2);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                AppCompatDelegate.m603V(-1);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/settings/ThemeLayout$Item;", "", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "layoutId", "textId", "imageId", "<init>", "(Landroid/view/View;III)V", "Landroid/widget/RelativeLayout;", "a", "Landroid/widget/RelativeLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/widget/RelativeLayout;", TtmlNode.TAG_LAYOUT, "Landroid/widget/TextView;", "Landroid/widget/TextView;", "c", "()Landroid/widget/TextView;", "text", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "image", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Item {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final RelativeLayout layout;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final TextView text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final ImageView image;

        public Item(View view, int i3, int i4, int i5) {
            Intrinsics.m151744j(view, "view");
            View viewFindViewById = view.findViewById(i3);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            this.layout = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(i4);
            Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
            this.text = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(i5);
            Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
            this.image = (ImageView) viewFindViewById3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ImageView getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final RelativeLayout getLayout() {
            return this.layout;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getText() {
            return this.text;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/settings/ThemeLayout$Mode;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Mode {
        Night,
        Day,
        Auto;


        /* JADX INFO: renamed from: g */
        private static final /* synthetic */ EnumEntries f115531g = EnumEntriesKt.m151454a(m106766a());
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f115532a;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.Day.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.Night.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.Auto.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f115532a = iArr;
        }
    }

    public ThemeLayout(Preferences prefs, View view, Colors colors) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(view, "view");
        this.prefs = prefs;
        this.colors = colors;
        Item item = new Item(view, R.id.f115335X0, R.id.f115337Y0, R.id.f115333W0);
        this.day = item;
        Item item2 = new Item(view, R.id.f115345b1, R.id.f115348c1, R.id.f115342a1);
        this.night = item2;
        Item item3 = new Item(view, R.id.f115329U0, R.id.f115331V0, R.id.f115327T0);
        this.auto = item3;
        item.getLayout().setOnClickListener(this);
        item2.getLayout().setOnClickListener(this);
        item3.getLayout().setOnClickListener(this);
        int i3 = WhenMappings.f115532a[INSTANCE.m106761a(prefs).ordinal()];
        if (i3 == 1) {
            m106758b();
        } else if (i3 == 2) {
            m106759c();
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            m106757a();
        }
    }

    public /* synthetic */ ThemeLayout(Preferences preferences, View view, Colors colors, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(preferences, view, (i3 & 4) != 0 ? null : colors);
    }

    /* JADX INFO: renamed from: a */
    private final void m106757a() {
        this.auto.getText().setTextColor(ContextCompat.getColor(this.auto.getText().getContext(), com.kursx.smartbook.res.R.color.f114183H));
        this.auto.getImage().setImageResource(R.drawable.f115283e);
        this.auto.getLayout().setSelected(true);
    }

    /* JADX INFO: renamed from: b */
    private final void m106758b() {
        this.day.getText().setTextColor(ContextCompat.getColor(this.day.getText().getContext(), com.kursx.smartbook.res.R.color.f114183H));
        this.day.getImage().setImageResource(R.drawable.f115285g);
        this.day.getLayout().setSelected(true);
    }

    /* JADX INFO: renamed from: c */
    private final void m106759c() {
        this.night.getText().setTextColor(ContextCompat.getColor(this.night.getText().getContext(), com.kursx.smartbook.res.R.color.f114183H));
        this.night.getImage().setImageResource(R.drawable.f115287i);
        this.night.getLayout().setSelected(true);
    }

    /* JADX INFO: renamed from: d */
    private final void m106760d(View v2) {
        int color;
        Colors colors = this.colors;
        if (colors != null) {
            Context context = v2.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            color = colors.m108900d(context);
        } else {
            color = ContextCompat.getColor(v2.getContext(), com.kursx.smartbook.res.R.color.f114208t);
        }
        this.day.getText().setTextColor(color);
        this.night.getText().setTextColor(color);
        this.auto.getText().setTextColor(color);
        this.day.getImage().setImageResource(R.drawable.f115284f);
        this.night.getImage().setImageResource(R.drawable.f115286h);
        this.auto.getImage().setImageResource(R.drawable.f115282d);
        this.day.getLayout().setSelected(false);
        this.night.getLayout().setSelected(false);
        this.auto.getLayout().setSelected(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        Intrinsics.m151744j(v2, "v");
        m106760d(v2);
        int id = v2.getId();
        if (id == R.id.f115335X0) {
            m106758b();
            this.prefs.m104931C(SBKey.SETTINGS_THEME.f112704c, "Day");
        } else if (id == R.id.f115345b1) {
            m106759c();
            this.prefs.m104931C(SBKey.SETTINGS_THEME.f112704c, "Night");
        } else if (id == R.id.f115329U0) {
            m106757a();
            this.prefs.m104931C(SBKey.SETTINGS_THEME.f112704c, "Auto");
        }
        INSTANCE.m106762b(this.prefs);
    }
}
