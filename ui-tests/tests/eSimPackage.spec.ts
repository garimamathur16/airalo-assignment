import { test } from '@playwright/test';
import { HomePage } from '../pages/HomePage';
import { CountryPage } from '../pages/CountryPage';
import { eSimPackageTestData } from '../setup/eSimPackage.data';

test('Verify selected package price matches Buy Now price',
    async ({ page }) => {

        const homePage = new HomePage(page);

        const countryPage = new CountryPage(page);

        await test.step('Open website', async () => {
            await homePage.navigate();
            await homePage.acceptCookiesIfPresent();
            }
        );

        await test.step('Search and select country', async () => {
            await homePage.searchCountry(eSimPackageTestData.country);
            await homePage.selectCountry(eSimPackageTestData.country);
            }
        );

        await test.step('Select package', async () => {
            await countryPage.selectPlanType(eSimPackageTestData.planType);
            await countryPage.selectPackageByDuration(eSimPackageTestData.packageDuration);
            }
        );

        await test.step('Verify package price', async () => {
            await countryPage.verifyPriceMatchesBuyNowPrice(eSimPackageTestData.packageDuration);
            }
        );
    }
);