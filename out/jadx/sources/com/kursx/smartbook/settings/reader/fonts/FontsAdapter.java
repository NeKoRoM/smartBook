package com.kursx.smartbook.settings.reader.fonts;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.json.C13474fc;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.fonts.Fonts;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010,R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R$\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u00140/j\b\u0012\u0004\u0012\u00020\u0014`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0014048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0014088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00106R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0014088\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010<¨\u0006>"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/fonts/FontsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/settings/reader/fonts/FontHolder;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/settings/fonts/Fonts;", "fonts", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/prefs/SBKey;", C14170v8.h.f104159W, "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lkotlin/Function0;", "", "redrawText", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/settings/fonts/Fonts;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/prefs/SBKey;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lkotlin/jvm/functions/Function0;)V", "", C14170v8.h.f104147L, "", CampaignEx.JSON_KEY_AD_K, "(I)Ljava/lang/String;", "", "r", "()Ljava/lang/Object;", C13474fc.c.f100190b, "l", "(Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "viewType", C13832nb.f102296q, "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/settings/reader/fonts/FontHolder;", "holder", "m", "(Lcom/kursx/smartbook/settings/reader/fonts/FontHolder;I)V", "getItemCount", "()I", "j", "Landroid/content/Context;", "Lcom/kursx/smartbook/settings/fonts/Fonts;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/prefs/SBKey;", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "o", "Lkotlin/jvm/functions/Function0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", TtmlNode.TAG_P, "Ljava/util/ArrayList;", "appFonts", "", CampaignEx.JSON_KEY_AD_Q, "Ljava/util/List;", "mappedList", "", "loadedFonts", "s", "getData", "()Ljava/util/List;", "data", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FontsAdapter extends RecyclerView.Adapter<FontHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Fonts fonts;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final SBKey key;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function0 redrawText;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final ArrayList appFonts;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final List mappedList;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final List loadedFonts;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final List data;

    /* JADX WARN: Code duplicated, block: B:24:0x00ee  */
    public FontsAdapter(Context context, Fonts fonts, Preferences prefs, SBKey key, DirectoriesManager directoriesManager, Function0 redrawText) {
        List arrayList;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(redrawText, "redrawText");
        this.context = context;
        this.fonts = fonts;
        this.prefs = prefs;
        this.key = key;
        this.directoriesManager = directoriesManager;
        this.redrawText = redrawText;
        ArrayList arrayListH = CollectionsKt.m151036h("Monospace", "Sans Serif", "Serif");
        this.appFonts = arrayListH;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayListH, 10));
        Iterator it = arrayListH.iterator();
        while (it.hasNext()) {
            arrayList2.add(StringsKt.m157963J(StringExtensionsKt.m108765d((String) it.next()), " ", "_", false, 4, null));
        }
        this.mappedList = arrayList2;
        File[] fileArrListFiles = this.directoriesManager.getFontsDir().listFiles();
        if (fileArrListFiles != null) {
            ArrayList<File> arrayList3 = new ArrayList();
            for (File file : fileArrListFiles) {
                Intrinsics.m151741g(file);
                if (FilesKt.m151511q(file).length() > 0) {
                    String name = file.getName();
                    Intrinsics.m151743i(name, "getName(...)");
                    if (StringsKt.m157979y(name, ".ttf", true) && !this.mappedList.contains(StringsKt.m157963J(StringExtensionsKt.m108765d(FilesKt.m151511q(file)), " ", "_", false, 4, null))) {
                        arrayList3.add(file);
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(arrayList3, 10));
            for (File file2 : arrayList3) {
                Intrinsics.m151741g(file2);
                arrayList4.add(FilesKt.m151511q(file2));
            }
            arrayList = CollectionsKt.m151143r1(arrayList4);
            arrayList = arrayList == null ? new ArrayList() : arrayList;
        }
        this.loadedFonts = arrayList;
        this.data = CollectionsKt.m151143r1(CollectionsKt.m151106T0(this.appFonts, arrayList));
    }

    /* JADX INFO: renamed from: k */
    private final String m107692k(int position) {
        return this.loadedFonts.contains(this.data.get(position)) ? (String) this.data.get(position) : StringsKt.m157963J(StringExtensionsKt.m108765d((String) this.data.get(position)), " ", "_", false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m107693o(FontHolder fontHolder, FontsAdapter fontsAdapter, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(fontHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            int size = fontsAdapter.data.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (Intrinsics.m151739e(fontsAdapter.m107692k(i3), fontsAdapter.m107696r())) {
                    if (i3 == iIntValue) {
                        break;
                    }
                    fontsAdapter.notifyItemChanged(i3);
                    break;
                }
            }
            fontsAdapter.prefs.m104931C(fontsAdapter.key, fontsAdapter.m107692k(iIntValue));
            fontsAdapter.notifyItemChanged(iIntValue);
            fontsAdapter.redrawText.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m107694p(FontHolder fontHolder, final FontsAdapter fontsAdapter, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(fontHolder);
        if (numM108801v != null) {
            final int iIntValue = numM108801v.intValue();
            if (!fontsAdapter.appFonts.contains(fontsAdapter.data.get(iIntValue))) {
                DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                Context context = fontsAdapter.context;
                MaterialDialog.m43403v(dialogBuilder.m108235f(context, context.getString(R.string.f117887v0) + "?", R.string.f117832p), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.settings.reader.fonts.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FontsAdapter.m107695q(this.f116592b, iIntValue, (MaterialDialog) obj);
                    }
                }, 2, null).show();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m107695q(FontsAdapter fontsAdapter, int i3, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        String str = (String) fontsAdapter.data.get(i3);
        if (Intrinsics.m151739e(fontsAdapter.data.get(i3), fontsAdapter.m107696r())) {
            fontsAdapter.prefs.m104937I(fontsAdapter.key);
        }
        fontsAdapter.loadedFonts.remove(str);
        fontsAdapter.data.remove(i3);
        new File(fontsAdapter.directoriesManager.getFontsDir(), str + FileExtension.TTF).delete();
        fontsAdapter.notifyItemRemoved(i3);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: r */
    private final Object m107696r() {
        String strM104991a = this.key.m104991a();
        if (Intrinsics.m151739e(strM104991a, SBKey.SETTINGS_TYPEFACE.f112711c.m104991a())) {
            return this.fonts.m107259e("en");
        }
        if (Intrinsics.m151739e(strM104991a, SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c.m104991a())) {
            return this.fonts.m107260f();
        }
        if (Intrinsics.m151739e(strM104991a, SBKey.SETTINGS_ZH_TYPEFACE.f112715c.m104991a())) {
            return this.fonts.mo107257b("zh");
        }
        if (Intrinsics.m151739e(strM104991a, SBKey.SETTINGS_BIONIC_TYPEFACE.f112679c.m104991a())) {
            return this.fonts.mo107256a();
        }
        throw new IllegalArgumentException("Unknown key " + this.key.m104991a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    /* JADX INFO: renamed from: l */
    public final void m107697l(String fileName) {
        Intrinsics.m151744j(fileName, "fileName");
        String strW1 = StringsKt.m158078w1(fileName, FileExtension.TTF.getValue().length());
        this.data.remove(strW1);
        this.loadedFonts.remove(strW1);
        this.data.add(strW1);
        this.loadedFonts.add(strW1);
        notifyItemInserted(this.data.size() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(FontHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        View view = holder.itemView;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        String strM107692k = m107692k(position);
        textView.setTypeface(this.fonts.m107261g(strM107692k));
        textView.setText((CharSequence) this.data.get(position));
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), Intrinsics.m151739e(m107696r(), strM107692k) ? com.kursx.smartbook.res.R.color.f114183H : com.kursx.smartbook.res.R.color.f114198j));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public FontHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final FontHolder fontHolder = new FontHolder(new TextView(this.context));
        fontHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.reader.fonts.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FontsAdapter.m107693o(fontHolder, this, view);
            }
        });
        fontHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.settings.reader.fonts.g
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return FontsAdapter.m107694p(fontHolder, this, view);
            }
        });
        return fontHolder;
    }
}
