package com.bykv.p040vk.openvk.preload.geckox.p071d;

import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5568a;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5610a extends AbstractC5568a<UpdatePackage, UpdatePackage> {
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5568a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String mo55972a(UpdatePackage updatePackage) {
        int packageType = updatePackage.getPackageType();
        if (packageType == 0) {
            return "branch_zip";
        }
        if (packageType == 1) {
            return "branch_single_file";
        }
        throw new RuntimeException("unknow file type: ".concat(String.valueOf(packageType)));
    }
}
