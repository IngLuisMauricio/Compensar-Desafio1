const { createEsmPreset } = require('jest-preset-angular/presets');

module.exports = {
  ...createEsmPreset({
    tsconfig: '<rootDir>/tsconfig.spec.json',
    stringifyContentPathRegex: '\\.(html|svg)$'
  }),
  displayName: 'app_web',
  setupFilesAfterEnv: ['<rootDir>/src/test-setup.ts'],
  testEnvironment: 'jsdom',
  transformIgnorePatterns: ['node_modules/(?!(@angular|rxjs|tslib)/)'],
  transform: {
    '^.+\\.(ts|mjs|js|html|svg)$': [
      'jest-preset-angular',
      {
        tsconfig: '<rootDir>/tsconfig.spec.json',
        stringifyContentPathRegex: '\\.(html|svg)$',
        useESM: true
      }
    ]
  },
  collectCoverageFrom: [
    'src/app/shared/models/**/*.ts',
    'src/app/shared/services/api-url.service.ts',
    'src/app/shared/services/session.service.ts',
    'src/app/core/**/domain/**/*.ts',
    'src/app/core/**/infrastructure/**/*.ts',
    '!src/app/**/*.spec.ts'
  ],
  coverageThreshold: {
    global: {
      branches: 90,
      functions: 90,
      lines: 90,
      statements: 90
    }
  }
};
