import { faker } from "@faker-js/faker";

export const createRandomUser = () => {
  return [
    faker.string.uuid(),
    faker.internet.username(),
    faker.internet.email(),
    faker.internet.password(),
  ];
};

console.log(createRandomUser());
