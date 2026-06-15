import { Page } from '@playwright/test';

export class BasePage {
    constructor(protected page: Page) {}

    async acceptCookiesIfPresent(): Promise<void> {
        const acceptButton = this.page.getByRole('button', {
            name: 'Accept basic cookies'
        });

        if (await acceptButton.isVisible({ timeout: 3000 }).catch(() => false)) {
            await acceptButton.click();
        }
    }
}