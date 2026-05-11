import { mkdir, copyFile, rm, readdir } from 'node:fs/promises';
import { dirname, join } from 'node:path';
import { fileURLToPath } from 'node:url';

const root = dirname(fileURLToPath(import.meta.url));
const projectRoot = dirname(root);
const srcDir = join(projectRoot, 'src');
const distDir = join(projectRoot, 'dist');

await rm(distDir, { recursive: true, force: true });
await mkdir(distDir, { recursive: true });

for (const name of await readdir(srcDir)) {
  const sourcePath = join(srcDir, name);
  const targetPath = join(distDir, name);
  await copyFile(sourcePath, targetPath);
}

