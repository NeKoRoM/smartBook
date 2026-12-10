package com.kursx.smartbook.export.anki;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.kursx.smartbook.export.databinding.FragmentExportBinding;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/export/anki/AnkiExport;", "", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "ankiApi", "<init>", "(Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/export/anki/AnkiApi;)V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/export/databinding/FragmentExportBinding;", "viewBinding", "", "c", "(Landroid/content/Context;Lcom/kursx/smartbook/export/databinding/FragmentExportBinding;)V", "a", "Lcom/kursx/smartbook/db/DatabaseHelper;", "getDatabaseHelper", "()Lcom/kursx/smartbook/db/DatabaseHelper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "()Lcom/kursx/smartbook/export/anki/AnkiApi;", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnkiExport {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AnkiApi ankiApi;

    public AnkiExport(DatabaseHelper databaseHelper, Preferences prefs, AnkiApi ankiApi) {
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(ankiApi, "ankiApi");
        this.databaseHelper = databaseHelper;
        this.prefs = prefs;
        this.ankiApi = ankiApi;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnkiApi getAnkiApi() {
        return this.ankiApi;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }

    /* JADX INFO: renamed from: c */
    public final void m102698c(Context context, FragmentExportBinding viewBinding) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(viewBinding, "viewBinding");
        Spinner spinner = viewBinding.f109288h.getSpinner();
        int i3 = R.layout.f117454m;
        Map mapM102681n = this.ankiApi.m102681n();
        ArrayList arrayList = new ArrayList(mapM102681n.size());
        Iterator it = mapM102681n.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getValue());
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(context, i3, arrayList));
        Spinner spinner2 = viewBinding.f109291k.getSpinner();
        int i4 = com.kursx.smartbook.export.R.layout.f109233c;
        List listM102715a = DeckType.INSTANCE.m102715a();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM102715a, 10));
        Iterator it2 = listM102715a.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((DeckType) it2.next()).m102714k(context));
        }
        spinner2.setAdapter((SpinnerAdapter) new ArrayAdapter(context, i4, arrayList2.toArray(new String[0])));
        viewBinding.f109288h.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.export.anki.AnkiExport$init$3
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                Preferences prefs = this.f109260b.getPrefs();
                SBKey.ANKI_DECK anki_deck = SBKey.ANKI_DECK.f112569c;
                Map mapM102681n2 = this.f109260b.getAnkiApi().m102681n();
                ArrayList arrayList3 = new ArrayList(mapM102681n2.size());
                Iterator it3 = mapM102681n2.entrySet().iterator();
                while (it3.hasNext()) {
                    arrayList3.add(Long.valueOf(((Number) ((Map.Entry) it3.next()).getKey()).longValue()));
                }
                prefs.m104930B(anki_deck, ((Number) arrayList3.get(position)).longValue());
            }
        });
        viewBinding.f109291k.setOnItemSelectedListener(new AnkiExport$init$4(this, context, viewBinding));
        Long lM102678k = this.ankiApi.m102678k();
        if (lM102678k != null) {
            DeckType deckTypeM102672d = this.ankiApi.m102672d();
            Spinner spinner3 = viewBinding.f109288h.getSpinner();
            Map mapM102681n2 = this.ankiApi.m102681n();
            ArrayList arrayList3 = new ArrayList(mapM102681n2.size());
            Iterator it3 = mapM102681n2.entrySet().iterator();
            while (it3.hasNext()) {
                arrayList3.add(Long.valueOf(((Number) ((Map.Entry) it3.next()).getKey()).longValue()));
            }
            spinner3.setSelection(arrayList3.indexOf(lM102678k));
            Spinner spinner4 = viewBinding.f109291k.getSpinner();
            List listM102715a2 = DeckType.INSTANCE.m102715a();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(listM102715a2, 10));
            Iterator it4 = listM102715a2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((DeckType) it4.next()).getName());
            }
            spinner4.setSelection(arrayList4.indexOf(deckTypeM102672d.getName()));
        }
    }
}
