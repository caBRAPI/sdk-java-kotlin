package br.com.cabrapi.sdk;

import br.com.cabrapi.sdk.client.CoreClient;
import br.com.cabrapi.sdk.module.affiliate.AffiliatesModule;
import br.com.cabrapi.sdk.module.category.CategoriesModule;
import br.com.cabrapi.sdk.module.coupon.CouponsModule;
import br.com.cabrapi.sdk.module.page.PagesModule;
import br.com.cabrapi.sdk.module.payment.PaymentsModule;
import br.com.cabrapi.sdk.module.product.ProductsModule;
import br.com.cabrapi.sdk.module.store.StoresModule;
import br.com.cabrapi.sdk.module.webhook.WebhooksModule;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
public class caBRAPI {

    @Getter(AccessLevel.NONE)
    private final CoreClient core;
    private final AffiliatesModule affiliates;
    private final ProductsModule products;
    private final StoresModule stores;
    private final WebhooksModule webhooks;
    private final CategoriesModule categories;
    private final CouponsModule coupons;
    private final PaymentsModule payments;
    private final PagesModule pages;

    public caBRAPI(String apiKey) {
        this(new CoreClient.Options(apiKey));
    }

    public caBRAPI(CoreClient.Options options) {
        this.core = new CoreClient(options);
        this.affiliates = new AffiliatesModule(core);
        this.products = new ProductsModule(core);
        this.stores = new StoresModule(core);
        this.webhooks = new WebhooksModule(core);
        this.categories = new CategoriesModule(core);
        this.coupons = new CouponsModule(core);
        this.payments = new PaymentsModule(core);
        this.pages = new PagesModule(core);
    }
}
