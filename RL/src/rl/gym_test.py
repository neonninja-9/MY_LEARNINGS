import gymnasium as gym
env = gym.make("CartPole-v1")
observation, info = env.reset()
print(observation)


action = env.action_space.sample()
observation, reward, terminater, truncated, info = env.step(action)