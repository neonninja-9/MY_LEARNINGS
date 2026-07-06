import numpy as np
import matplotlib.pyplot as plt
from sklearn.datasets import make_blobs

class Perceptron:
    def __init__(self, learning_rate=0.01, epochs=1000):
        """
        Initializes the Perceptron model.
        """
        self.lr = learning_rate
        self.epochs = epochs
        self.weights = None
        self.bias = None

    def _activation(self, z):
        """
        The Step Function: Returns 1 if z >= 0, else 0.
        """
        return np.where(z >= 0, 1, 0)

    def fit(self, X, y):
        """
        Trains the Perceptron using the Perceptron Trick.
        """
        n_samples, n_features = X.shape

        # Initialize weights and bias to zero
        self.weights = np.zeros(n_features)
        self.bias = 0

        # Training loop
        for _ in range(self.epochs):
            for idx, x_i in enumerate(X):
                # 1. Calculate the linear output (dot product + bias)
                linear_output = np.dot(x_i, self.weights) + self.bias

                # 2. Pass through activation function
                y_predicted = self._activation(linear_output)

                # 3. Calculate error and apply the update rule
                error = y[idx] - y_predicted
                update = self.lr * error

                self.weights += update * x_i
                self.bias += update

    def predict(self, X):
        """
        Predicts the class labels for new data.
        """
        linear_output = np.dot(X, self.weights) + self.bias
        return self._activation(linear_output)

# ==========================================
# Testing the Perceptron on Dummy Data
# ==========================================

if __name__ == "__main__":
    # 1. Generate linearly separable data (2 classes, 2 features)
    X, y = make_blobs(n_samples=150, n_features=2, centers=2, cluster_std=1.05, random_state=2)

    # 2. Instantiate and train the Perceptron
    p = Perceptron(learning_rate=0.01, epochs=100)
    p.fit(X, y)

    # 3. Visualize the results
    def plot_decision_boundary(X, y, model):
        plt.figure(figsize=(10, 6))
        # Plot the data points
        plt.scatter(X[:, 0], X[:, 1], marker='o', c=y, edgecolors='k', cmap=plt.cm.bwr)

        # Calculate the decision boundary line
        # Equation: w1*x1 + w2*x2 + b = 0  =>  x2 = -(w1*x1 + b) / w2
        x1_min, x1_max = X[:, 0].min() - 1, X[:, 0].max() + 1
        x1_values = np.array([x1_min, x1_max])

        # Avoid division by zero in case w2 is exactly 0
        if model.weights[1] != 0:
            x2_values = -(model.weights[0] * x1_values + model.bias) / model.weights[1]
            plt.plot(x1_values, x2_values, color='black', linestyle='--', label='Decision Boundary')

        plt.xlabel("Feature 1 ($x_1$)")
        plt.ylabel("Feature 2 ($x_2$)")
        plt.title("Perceptron Decision Boundary")
        plt.legend()
        print("Saving plot to decision_boundary.png")
        plt.savefig("decision_boundary.png")

    plot_decision_boundary(X, y, p)
